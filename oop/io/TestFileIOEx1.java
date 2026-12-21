package tw.pinhan.javaproject.oop.io;

import java.io.File;
import java.io.IOException;

public class TestFileIOEx1 {

	public static void main(String[] args) throws IOException {
		File file1 = new File("c:/temp","hello.txt");
		File file2 = new File("c:/temp");
		if(file1.exists()) {
			System.out.println("Name:" +file1.getName());
			System.out.println("Length:" +file1.length());
			System.out.println("Parent:" +file1.getParent());
			System.out.println("Path:" +file1.getPath());
			file1.delete();
			file2.delete();
		}else {
			
			
			if(!file2.exists()) {
				file2.mkdirs();
			}
			
			file2.mkdirs();
			file1.createNewFile();
			System.out.println("file1 created");
			
		}

	}

}
