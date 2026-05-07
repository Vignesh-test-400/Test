package Collection;

import java.util.ArrayList;

public class Arraylist1 {

	public static void main(String[] args) {
		ArrayList<String> name = new ArrayList<String>();
		
		name.add("tcs");
		name.add("tcs12");
		name.add("tcs34");
		name.add("tcs56");
		name.add("tcs78");
		name.add("tcs91");
		name.add("tcs23");
		
		System.out.println(name.get(5));
		System.out.println(name.remove(5));
		System.out.println(name);
		System.out.println(name.size());
		System.out.println(name.contains("tcs12"));
		System.out.println(name.isEmpty());
		System.out.println(name);
		name.clear();
		System.out.println(name.isEmpty());
		
	}
}
