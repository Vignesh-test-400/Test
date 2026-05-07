package Java_io;

	import java.io.BufferedReader;
	import java.io.File;
	import java.io.FileReader;
	import java.io.IOException;

	public class Read_TextFile {
		public static void main(String[] args) throws IOException {
			
			File a = new File("D:\\TESTING\\Automation testing\\praticle\\Test1.txt");
			
			FileReader b = new FileReader(a);
			BufferedReader c = new BufferedReader(b);
			String d;
		while((d=c.readLine())!=null) {
			System.out.println(d);
		}
			
	}
	}
