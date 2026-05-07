package Java_io;

import java.io.File;
import java.io.IOException;

public class Javaio {

	public static void main(String[] args) throws IOException {
		
		File a = new File("D:\\TESTING\\Automation testing\\praticle");
		
		File[] b=a.listFiles();
		for(File c:b)
		
	System.out.println(c);
	
	}
}
