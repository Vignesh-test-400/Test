package Java_io;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import javax.imageio.stream.FileImageOutputStream;

public class Write_propertiesfile {
	public static void main(String[] args) throws IOException {
		
		File a = new File("D:\\TESTING\\Automation testing\\praticle\\test2.properties");
		
		FileInputStream b= new FileInputStream(a);
		
		Properties c= new Properties();
		
		c.load(b);
		
		c.setProperty("mobilenumber", "123475755");
		
		FileOutputStream d =new FileOutputStream(a);
		
		c.store(d, "New data append");
		
		b.close();
		d.close();
		
		
		
}
}