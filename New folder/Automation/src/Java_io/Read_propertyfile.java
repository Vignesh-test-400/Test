package Java_io;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Read_propertyfile {
	public static void main(String[] args) throws IOException {
		
		File a = new File("D:\\TESTING\\Automation testing\\praticle\\test2.properties");
		
		FileInputStream b= new FileInputStream(a);
		
		Properties c= new Properties();
		
		c.load(b);
		
		String d=c.getProperty("url");
		
		System.out.println(d);
		
		b.close();
	}
}
