package com.proiot.torque.controller;


import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class TorqueConnect {
	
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
            if (i > 0 && i % bytesPerLine == 0) {
                sb.append("\n");
            }
            sb.append(String.format("%02X ", bytes[i]));
        }
        return sb.toString().trim();
    }
    private static String backDataStringWithNewLines(String str, int charsPerLine) {
        StringBuilder sb = new StringBuilder(str.length() + str.length() / charsPerLine);
        for (int i = 0; i < str.length(); i++) {
            if (i > 0 && i % charsPerLine == 0) {
                sb.append("\n");
            }
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }
    
    private static BlockingQueue<byte[]> dataQueue = new LinkedBlockingQueue<>();
    
    private static void messageFromPort(Socket socket) {
		
		try {
			InputStream inputStream = socket.getInputStream();
			byte[] bytesFrom = new byte[1025];
			while(true) {
				int iRx = inputStream.read(bytesFrom);
				if (iRx>0) {
					byte[] actualData = new byte[iRx];
					System.arraycopy(bytesFrom, 0, actualData, 0, iRx);
					dataQueue.put(actualData);

				}
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
    
    private static void processData(Socket socket) {
        while (true) {
            try {
                byte[] actualData = dataQueue.take();  // 从队列中取出数据
                String reciveHexString = bytesToHex(actualData, 16);
                System.out.println("Listen data is " + reciveHexString);

                String listenDataFormatter = backDataStringWithNewLines(new String(actualData, StandardCharsets.US_ASCII), 16);
                System.out.println("from PF IS: " + listenDataFormatter);
                String MID = listenDataFormatter.substring(4, 8);
                System.out.println("Extracted data is " + MID);
                
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                e.printStackTrace();
                break;  // 结束循环
            }
        }
    }
    
    public String connectToPF(String ipAddress) {
        int port = 4545;
        String szData = "002000010060    00  ";

        try {
            Socket socket = connectToServer(ipAddress, port);
            if (socket != null && socket.isConnected()) {
                System.out.println("Connected");

                // 发送数据
                byte[] byData = createDataWithNUL(szData);
                System.out.println("Hexadecimal representation of byData: " + bytesToHex(byData, 16));
                sendData(socket, byData);

                // 接收数据
                byte[] bytesFrom = receiveData(socket);
                String hexRepresentation = bytesToHex(bytesFrom, 16);
                System.out.println("Hexadecimal representation of received data: " + bytesToHex(bytesFrom, 16));
                String formattedData = backDataStringWithNewLines(new String(bytesFrom, StandardCharsets.US_ASCII), 16);
                System.out.println(formattedData);

                Thread processBackData = new Thread(() -> processData(socket));
                processBackData.start();

                Thread listenTorquePort = new Thread(() -> messageFromPort(socket));
                listenTorquePort.start();

                

                return "Formatted Data: " + formattedData + ";Hexadecimal Data: " + hexRepresentation;   
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "Failed to connect";
    }
    
    public static void main(String[] args) {
        String ipAddress = "192.168.1.95"; // 替换为实际的IP地址
        int port = 4545;
        String szData = "002000010060    00  ";
        //String szData ="002000030010    00  ";

        try {
            Socket socket = connectToServer(ipAddress, port);
            if (socket != null && socket.isConnected()) {
                System.out.println("Connected");

                // 发送数据
                byte[] byData = createDataWithNUL(szData);
                System.out.println("Hexadecimal representation of byData: " + bytesToHex(byData,16));
                sendData(socket, byData);

                // 接收数据
                byte[] bytesFrom = receiveData(socket);
                System.out.println("Hexadecimal representation of received data: " + bytesToHex(bytesFrom,16));
                String formattedData = backDataStringWithNewLines(new String(bytesFrom, StandardCharsets.US_ASCII), 16);
                System.out.println(formattedData);
                
                Thread processBackData = new Thread(() -> processData(socket));
                processBackData.start();
                
                Thread listenTorquePort = new Thread(() -> messageFromPort(socket));
                listenTorquePort.start();
                
                szData = "002000030010    00  ";
                byData = createDataWithNUL(szData);
                System.out.println("Hexadecimal representation of byData 2: " + bytesToHex(byData,16));
                sendData(socket, byData);
                
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

	

}
