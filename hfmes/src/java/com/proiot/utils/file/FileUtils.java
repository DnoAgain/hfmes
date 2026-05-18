
package com.proiot.utils.file;

import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.util.Enumeration;
import java.util.List;
import java.nio.*;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.apache.commons.lang3.StringUtils;


/**
 * 文件操作工具类
 * 实现文件的创建、删除、复制、压缩、解压以及目录的创建、删除、复制、压缩解压等功能
 * @author ClarkRao
 * @version 2015-02-06
 * 
 * 显然writeWithMappedByteBuffer方式性能最好，且在硬件配置较高情况下优势越加明显
在硬件配置较低情况下，writeWithFileChannerDMA比writeWithFileChannel性能稍好
在硬件配置较高情况下，writeWithFileChannerDMA和writeWithFileChannel的性能基本持平
此外，注意writeWithMappedByteBuffer方式除了占用JVM堆内存外，还要占用额外的native内存（Direct Byte Buffer内存）
 */
public class FileUtils  {
	
	public  static boolean createFile(String descFileName) {
		File file = new File(descFileName);
		if (file.exists()) {
			
			return false;
		}
		if (descFileName.endsWith(File.separator)) {
			return false;
		}
		System.out.println("fileutil create file:"+descFileName);
		if (!file.getParentFile().exists()) {
			if (!file.getParentFile().mkdirs()) {
				return false;
			}
		}
		try {
			if (file.createNewFile()) {
				
				return true;
			} else {
				return false;
			}
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}

	}
	public static boolean createFile(String descFileName, boolean replaceOld) {
		File file = new File(descFileName);
		if (file.exists()) {
			if (replaceOld == false) {
				return false;
			} else {
				file.delete();
				file = new File(descFileName);
			}
		}
		if (descFileName.endsWith(File.separator)) {
			return false;
		}
		System.out.println("fileutil create file:" + descFileName);
		if (!file.getParentFile().exists()) {
			if (!file.getParentFile().mkdirs()) {
				return false;
			}
		}
		try {
			if (file.createNewFile()) {

				return true;
			} else {
				return false;
			}
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}

	}
	
	public static void writeFile(String content, String filePath) {
		try {
			if (createFile(filePath)){
				FileWriter fileWriter = new FileWriter(filePath, true);
				BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
				bufferedWriter.write(content);
				bufferedWriter.close();
				fileWriter.close();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void simpleWrite(String content, String filePath) {
		if (!createFile(filePath))return;
		Path fileP = Paths.get(filePath);
		try {
			Files.write(fileP, content.getBytes("utf-8"));
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static void bufferedWrite(List<String> content, String filePath) {
		if (!createFile(filePath))return;
		Path fileP = Paths.get(filePath);
		Charset charset = Charset.forName("utf-8");

		try (BufferedWriter writer = Files.newBufferedWriter(fileP, charset)) {

			for (String line : content) {
				writer.write(line, 0, line.length());
				writer.newLine();
			}

		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static void writeWithBufferedOutputStream(List<String> content, String filePath) {
		if (!createFile(filePath))return;
		Path fileP = Paths.get(filePath);

		try (BufferedOutputStream outputStream = new BufferedOutputStream(Files.newOutputStream(fileP))) {

			for (String line : content) {
				outputStream.write(line.getBytes());
			}

		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static void simpleWriteListOfString(List<String> content, String filePath) {
		if (!createFile(filePath))return;
		Path fileP = Paths.get(filePath);
		Charset charset = Charset.forName("utf-8");

		try {

			Files.write(fileP, content,charset);

		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static void writeWithOutputStream(String content, String filePath) {
		if (!createFile(filePath))return;
		Path fileP = Paths.get(filePath);

		try (OutputStream outputStream = Files.newOutputStream(fileP)) {

			outputStream.write(content.getBytes());

		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static void writeWithFileChannel(String content, String filePath) {
		if (!createFile(filePath))return;
		try (RandomAccessFile randomAccessFile = new RandomAccessFile(new File(filePath), "rw")) {

			// move the cursor to the end of the file
			randomAccessFile.seek(randomAccessFile.length());

			// obtain the a file channel from the RandomAccessFile
			try (FileChannel fileChannel = randomAccessFile.getChannel()) {

				ByteBuffer buf = ByteBuffer.allocate(512);
				buf.clear();
				buf.put(content.getBytes());

				buf.flip();

				while (buf.hasRemaining()) {
					fileChannel.write(buf);
				}

			} catch (IOException e) {
				e.printStackTrace();
			}

		} catch (IOException e) {
			e.printStackTrace();
		}

	}
	
	public static void writeWithMemMappedBuffer(String content, String filePath) {
		if (!createFile(filePath))return;
		try (RandomAccessFile randomAccessFile = new RandomAccessFile(new File(filePath), "rw")) {

			// move the cursor to the end of the file
			randomAccessFile.seek(randomAccessFile.length());

			// obtain the a file channel from the RandomAccessFile
			try (FileChannel fileChannel = randomAccessFile.getChannel()) {

				// Map a content.getBytes().length byte region of the file to this memory buffer
				MappedByteBuffer memoryMappedbuffer = fileChannel.map(FileChannel.MapMode.READ_WRITE, fileChannel.position(),content.getBytes().length);

				memoryMappedbuffer.put(content.getBytes());

			} catch (IOException e) {
				e.printStackTrace();
			}

		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	
	
	public static void writeWithFileChannerDMA(String content, String outputFile) {

		if (!createFile(outputFile))
			return;
		long count = content.getBytes().length;

		InputStream inputStream = new ByteArrayInputStream(content.getBytes(Charset.forName("UTF-8")));

		try (RandomAccessFile randomAccessFile = new RandomAccessFile(new File(outputFile), "rw")) {

			// move the cursor to the end of the file
			randomAccessFile.seek(randomAccessFile.length());

			// obtain the a file channel from the RandomAccessFile
			try (FileChannel fileChannel = randomAccessFile.getChannel();
					ReadableByteChannel inputChannel = Channels.newChannel(inputStream);

			) {

				fileChannel.transferFrom(inputChannel, 0, count);

			} catch (IOException e) {
				e.printStackTrace();
			}

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static void writeWithFileChannerDMA(String content, String outputFile, boolean replaceOld) {

		if (!createFile(outputFile, replaceOld)) {
			if (replaceOld == false)
				return;

		}
		long count = content.getBytes().length;

		InputStream inputStream = new ByteArrayInputStream(content.getBytes(Charset.forName("UTF-8")));

		try (RandomAccessFile randomAccessFile = new RandomAccessFile(new File(outputFile), "rw")) {

			// move the cursor to the end of the file
			randomAccessFile.seek(randomAccessFile.length());

			// obtain the a file channel from the RandomAccessFile
			try (FileChannel fileChannel = randomAccessFile.getChannel();
					ReadableByteChannel inputChannel = Channels.newChannel(inputStream);

			) {

				fileChannel.transferFrom(inputChannel, 0, count);

			} catch (IOException e) {
				e.printStackTrace();
			}

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/***
	 * to avoiding UTF-8 error clark ,20220611
	 * 
	 * @param content
	 * @param outputFile
	 * @param replaceOld
	 */
	public static void writeWithFile(String content, String outputFile, boolean replaceOld) {

		if (!createFile(outputFile, replaceOld)) {
			if (replaceOld == false)
				return;

		}
		try {
			FileOutputStream fout = new FileOutputStream(outputFile);
			fout.write(content.getBytes(Charset.forName("UTF-8")));
			fout.close();
		} catch (FileNotFoundException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	

}
