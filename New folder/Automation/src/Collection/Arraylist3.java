package Collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class Arraylist3 {
	public static void main(String[] args) {
		ArrayList<String> name = new ArrayList<String>();
		
		name.add("tcs");
		name.add("tcs12");
		name.add("tcs34");
		
		/*
		 * for(int i=0 ; i <=name.size()-1; i++) { System.out.println(name.get(i)); }
		 */
		 
		/*
		 * for (String s : name){ System.out.println(s); }
		 */
	
		
		/*
		 * ListIterator <String> li=name.listIterator();
		 * 
		 * while(li.hasNext()) { System.out.println(li.next()); }
		 */
		
			 
		Iterator <String> li = name.iterator();
		while (li.hasNext())
		{
			System.out.println(li.next()); }
			
		}
	}

