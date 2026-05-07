 package String;

public class String_1 {

	public static void main (String[] args) {
		
		String a="Automation";
		String b="Testing";
		
		System.out.println(a.charAt(4));
		System.out.println(a.concat(b));
		System.out.println(a.indexOf('t'));
		System.out.println(a.lastIndexOf('t'));
		System.out.println(a.length());
		System.out.println(a.isEmpty());
		System.out.println(a.equals(b));
		
		String c="Focuson the goal";
				
		String[] d =c.split(" ");
		
		System.out.println(d[0]);
		System.out.println(d[1]);
		System.out.println(d[2]);
		System.out.println(d[3]);
		
		
	}
}
