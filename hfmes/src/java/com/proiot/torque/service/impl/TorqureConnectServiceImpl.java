package com.proiot.torque.service.impl;


import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Service;

import com.itextpdf.text.pdf.PdfStructTreeController.returnType;
import com.proiot.torque.domain.Torquremessage;
import com.proiot.torque.service.TorqureConnectService;
@Service
public class TorqureConnectServiceImpl implements TorqureConnectService{
	
	private static ConcurrentHashMap<String, ConnectionInfo> connectionMap = new ConcurrentHashMap<>();
    private static AtomicInteger requestIdCounter = new AtomicInteger(0);
    private static final Object connectionLock = new Object();
    private static final ExecutorService executorService = Executors.newCachedThreadPool();
    
    private static class ConnectionInfo {
    	Socket socket;
        final Object lock;
        final BlockingQueue<String> responseQueue;
        volatile boolean running; // 使用 volatile 关键字
        final String ipAddress;
        final int port;
        
        ConnectionInfo(Socket socket, Object lock, String ipAddress, int port) {
            this.socket = socket;
            this.lock = lock;
            this.responseQueue = new LinkedBlockingQueue<>();
            this.running = true;
            this.ipAddress = ipAddress;
            this.port = port;
        }
        
        @Override
        public String toString() {
            return "ConnectionInfo{" +
                    "ipAddress='" + ipAddress + '\'' +
                    ", port=" + port +
                    '}';
        }
        
        
    }
	
    private static Socket connectToServer(String ipAddress, int port) {
        try {
            return new Socket(InetAddress.getByName(ipAddress), port);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
	
	private static byte[] createDataWithNUL(String szData) {
        byte[] szDataBytes = szData.getBytes(StandardCharsets.UTF_8);
        byte[] byData = new byte[szDataBytes.length + 1];
        System.arraycopy(szDataBytes, 0, byData, 0, szDataBytes.length);
        byData[byData.length - 1] = 0;
        return byData;
    }

    private static void sendData(Socket socket, byte[] byData) throws IOException {
        OutputStream outputStream = socket.getOutputStream();
        outputStream.write(byData);
        outputStream.flush();
    }

    private static byte[] receiveData(Socket socket) throws IOException {
        InputStream inputStream = socket.getInputStream();
        byte[] bytesFrom = new byte[1025];
        int iRx = inputStream.read(bytesFrom);
        byte[] actualData = new byte[iRx];
        System.arraycopy(bytesFrom, 0, actualData, 0, iRx);
        return actualData;
    }

    private static String bytesToHex(byte[] bytes, int bytesPerLine) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < bytes.length; i++) {
            if (bytesPerLine > 0 && i > 0 && i % bytesPerLine == 0) {
                sb.append("\n");
            }
            sb.append(String.format("%02X ", bytes[i]));
        }
        return sb.toString().trim();
    }
    private static String backDataStringWithNewLines(String str, int charsPerLine) {
    	if (charsPerLine == 0) {
            return str;
        }
    	
        StringBuilder sb = new StringBuilder(str.length() + str.length() / charsPerLine);
        for (int i = 0; i < str.length(); i++) {
            if ( i > 0 && i % charsPerLine == 0) {
                sb.append("\n");
            }
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }
    
    private String getConnectionKey(String ipAddress, int port) {
        return ipAddress + ":" + port;
    }
    
    private static String extractMIX(String data) {
        // 假设请求ID包含在响应的字符中
        return data.length() >= 8 ? data.substring(4, 8) : null;
    }
    
    private boolean tryAcquireLock(Object lock) {
       
        synchronized (lock) {
           
            return true; 
        }
    }
    
    
    
    public String connectToPF(String ipAddress, int port) {
    	String szData = "002000010060    00  ";
        String connectionKey = getConnectionKey(ipAddress, port);
        
        connectionMap.computeIfAbsent(connectionKey, key -> {
            Object lock = new Object();
            Socket socket = connectToServer(ipAddress, port);
            if (socket != null && socket.isConnected()) {
                ConnectionInfo connectionInfo = new ConnectionInfo(socket, lock, ipAddress, port);
                executorService.submit(() -> messageFromPort(connectionInfo));
                return connectionInfo;
            }
            return null;
        });

        ConnectionInfo connectionInfo = connectionMap.get(connectionKey);
        if (connectionInfo != null) {
            synchronized (connectionInfo.lock) {
                try {
                    if (connectionInfo.socket != null && connectionInfo.socket.isConnected()) {
                        byte[] byData = createDataWithNUL(szData);
                        System.out.println("Hexadecimal representation of byData: " + bytesToHex(byData, 16));
                        sendData(connectionInfo.socket, byData);
                        
                        String response1 = connectionInfo.responseQueue.take();
                        return response1 + ";sendData:\n" + szData;
                    }
                } catch (IOException | InterruptedException e) {
                    e.printStackTrace();
                    disconnectAndReleaseLock(ipAddress, port);
                    return "Failed to connect due to exception: " + e.getMessage() + ";";
                }
            }
        }
        return "Failed to connect;";
    }
    
    public ConnectionInfo connectToPFAgain(String ipAddress, int port) {
        String connectionKey = getConnectionKey(ipAddress, port);
        synchronized (connectionLock) {
            Socket socket = connectToServer(ipAddress, port);
            if (socket != null && socket.isConnected()) {
                ConnectionInfo connectionInfo = new ConnectionInfo(socket, new Object(),ipAddress, port);
                Thread listenTorquePort = new Thread(() -> messageFromPort(connectionInfo));
                listenTorquePort.start();
                connectionMap.put(connectionKey, connectionInfo);
                return connectionInfo;
            }
        }
        return null;
    }
    
    public String disconnectAndReleaseLock(String ipAddress, int port) {
    	 String connectionKey = getConnectionKey(ipAddress, port);
         ConnectionInfo connectionInfo = connectionMap.remove(connectionKey);
         if (connectionInfo != null) {
             synchronized (connectionInfo.lock) {
                 if (connectionInfo.socket != null) {
                     try {
                         connectionInfo.running = false;
                         connectionInfo.socket.close();
                         System.out.println("Socket closed for " + connectionKey);
                         return "Disconnected";
                     } catch (IOException e) {
                         e.printStackTrace();
                         return "Failed to disconnect due to exception: " + e.getMessage() + ";";
                     } finally {
                         connectionInfo.socket = null;
                     }
                 }
             }
         }
         return "Already disconnected";
    }
    
    
    
    public String sendMessageToTorqure(String MIX, String version, String ipAddress, int port) {
    	String connectionKey = getConnectionKey(ipAddress, port);
        System.err.println("connect key" + connectionKey);
        connectionMap.computeIfAbsent(connectionKey, key -> {
            Object lock = new Object();
            System.err.println("need to start again");
            Socket socket = connectToServer(ipAddress, port);
            if (socket != null && socket.isConnected()) {
                ConnectionInfo connectionInfo = new ConnectionInfo(socket, lock, ipAddress, port);
                executorService.submit(() -> messageFromPort(connectionInfo));
                return connectionInfo;
            }
            return null;
        });

        ConnectionInfo connectionInfo = connectionMap.get(connectionKey);
        
      
        
        System.err.println("connectioninfo is" + connectionInfo.toString());
        if (connectionInfo != null) {
            synchronized (connectionInfo.lock) {
                if (connectionInfo.socket == null || connectionInfo.socket.isClosed()) {
                    connectionInfo.socket = connectToServer(ipAddress, port);
                    System.err.println("need to start again");
                }
                try {
                    String requestId = String.format("%04d", requestIdCounter.incrementAndGet());
                    String messageToTorqure = generateString(MIX, version);
                    byte[] byData = createDataWithNUL(messageToTorqure);
                    System.out.println("Hexadecimal representation of byData: " + bytesToHex(byData, 16));
                    sendData(connectionInfo.socket, byData);
                    String response = connectionInfo.responseQueue.take();
                    return response + ";sendData:\n" + messageToTorqure;
                } catch (IOException | InterruptedException e) {
                    e.printStackTrace();
                    disconnectAndReleaseLock(ipAddress, port);
                    return "Failed to send message to PF;";
                }
            }
        }
        return "Failed to send message to PF;";
        
    }
    
    private void messageFromPort(ConnectionInfo connectionInfo) {

    	System.err.println("Thread started for connection: " + connectionInfo);
        while (connectionInfo.running) {
            try {
                if (connectionInfo.socket == null || connectionInfo.socket.isClosed()) {
                    System.err.println("Socket is closed, attempting to reconnect...");
                    connectionInfo.socket = connectToServer(connectionInfo.ipAddress, connectionInfo.port);
                    if (connectionInfo.socket == null || !connectionInfo.socket.isConnected()) {
                        System.err.println("Reconnection failed.");
                        continue;
                    }
                    System.err.println("Reconnected successfully.");
                }
                
                InputStream inputStream = connectionInfo.socket.getInputStream();
                byte[] bytesFrom = new byte[1025];
                System.err.println("Starting to read messages...");

                while (connectionInfo.running && !connectionInfo.socket.isClosed()) {
                    int iRx = inputStream.read(bytesFrom);
                    System.err.println("Read bytes: " + iRx);
                    if (iRx > 0) {
                        byte[] actualData = new byte[iRx];
                        System.arraycopy(bytesFrom, 0, actualData, 0, iRx);
                        String hexData = bytesToHex(actualData, 16);
                        String formattedData = backDataStringWithNewLines(new String(actualData, StandardCharsets.US_ASCII), 16).replace("\0", ".");
                        String formPfAnalyaz = backDataStringWithNewLines(new String(actualData, StandardCharsets.US_ASCII), 0).replace("\0", ".");
                        String response = "Formatted Data: \n" + formattedData + ";Hexadecimal Data: \n" + hexData;
                        System.err.println("Response: " + response);
                        try {
                            connectionInfo.responseQueue.put(response);
                        } catch (InterruptedException e) {
                            System.err.println("Interrupted while putting response in the queue: " + e.getMessage());
                            Thread.currentThread().interrupt(); // 重新设置中断状态
                            return; // 退出循环和线程
                        }

                        executorService.submit(() -> dealWithData(formPfAnalyaz, connectionInfo));
                    }
                }
            } catch (IOException e) {
                System.err.println("IOException in messageFromPort: " + e.getMessage());
                e.printStackTrace();
                // 尝试重连
                try {
                    Thread.sleep(5000); // 等待 5 秒后再尝试重连
                } catch (InterruptedException interruptedException) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        System.err.println("Thread exiting for connection: " + connectionInfo);
    }
    
    
    private void dealWithData(String data, ConnectionInfo connectionInfo) {
        // Implement your data processing logic here
        // For example:
    	String MIX = extractMIX(data);
        System.out.println("Processing data: " + data + ", Mix is" + MIX + ", torqure is" + connectionInfo.toString());
    }
    
    
    
    public static String generateString(String MIX, String version) {     
        String template = "0020%s%s    00  ";
        String result = String.format(template, MIX, version);
        return result;
    }
    
    public static void main(String[] args) {
    	TorqureConnectServiceImpl torqure = new TorqureConnectServiceImpl();
    	String str = "00260004001 0000";
    	String message = str.substring(4, 8);
    	System.err.println(message+"*");
        
    }

	

}
