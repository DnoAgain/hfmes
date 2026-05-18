package com.proiot.utils.file;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.CharBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.util.Scanner;
import java.util.zip.GZIPInputStream;

public class FileReader {
	static String path = "D:\\log\\proclog\\loganalysis\\0108161331_CHN-MY-1_1021235501.log";
	public static void stream() throws FileNotFoundException, IOException {  
        Long startTime = System.currentTimeMillis();  
        BufferedReader reader = getReader(new File(path));  
  
        String line;  
        while ((line = reader.readLine()) != null) {  
            // 空转  
        }  
        Long estimatedTime = System.currentTimeMillis() - startTime;  
        System.out.printf("stream Diff: %d ms\n", estimatedTime);  
  
    }  
  
    public static BufferedReader getReader(File f) throws FileNotFoundException, IOException {  
        BufferedReader reader = null;  
        if (f.getName().endsWith(".gz")) {  
            reader = new BufferedReader(new InputStreamReader(new GZIPInputStream(new FileInputStream(f))));  
        } else {  
            reader = new BufferedReader(new InputStreamReader(new FileInputStream(f)));  
        }  
        return reader;  
    }  
  
    public static void mem() throws IOException {  
        Long startTime = System.currentTimeMillis();  
        FileChannel fc = new FileInputStream(path).getChannel();  
        MappedByteBuffer byteBuffer = fc.map(FileChannel.MapMode.READ_ONLY, 0, fc.size());  
        //Charset charset = Charset.forName("US-ASCII");  
        Charset charset = Charset.forName("iso-8859-1");  
        CharsetDecoder decoder = charset.newDecoder();  
        CharBuffer charBuffer = decoder.decode(byteBuffer);  
        Scanner sc = new Scanner(charBuffer).useDelimiter(System.getProperty("line.separator"));  
        while (sc.hasNext()) {  
            sc.next();  
        }  
        fc.close();  
        Long estimatedTime = System.currentTimeMillis() - startTime;  
        System.out.printf("mem Diff: %d ms", estimatedTime);  
    }  
}
