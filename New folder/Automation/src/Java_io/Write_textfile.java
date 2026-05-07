package Java_io;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Write_textfile {
	public static void main(String[] args) throws IOException {
		
		File a = new File("D:\\TESTING\\Automation testing\\praticle\\test2.properties");
		
		FileWriter b = new FileWriter(a);
		BufferedWriter c = new BufferedWriter(b);
		c.newLine();
		c.write("Automation Testing");
		c.newLine();
		c.write("Automation Testing");
		
		c.close();
		b.close();
}
}