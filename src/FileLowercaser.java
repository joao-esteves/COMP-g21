package src;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.PipedOutputStream;

public class FileLowercaser implements Runnable {
	private File file;
	private PipedOutputStream outputStream;

	public FileLowercaser(File file, PipedOutputStream outputStream) {
		this.file = file;
		this.outputStream = outputStream;
	}

	@Override
	public void run() {
		try (FileReader f = new FileReader(file); BufferedReader in = new BufferedReader(f)) {
			int ch;
			while ((ch = in.read()) != -1) {
			  if (Character.isUpperCase(ch)) {
			    ch = Character.toLowerCase(ch);
			  }
			  outputStream.write(ch);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
}
