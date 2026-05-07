package javaprogramming;

import java.sql.Array;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class mergeandremoveduplicate {
	
	public static void main(String args[]) {
		
		List<Integer> a = Arrays.asList(1,1,2,3,4,4);
		List<Integer> b = Arrays.asList(5,8,7,4,8,5);
		
		 List<Integer> c = Stream.concat(a.stream(),b.stream()).distinct().toList();
		 System.out.println(c);
	}

}
