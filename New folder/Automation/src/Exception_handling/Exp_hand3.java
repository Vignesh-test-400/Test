package Exception_handling;

public class Exp_hand3 {
	public static void main(String[] args) {
		
		
	String a="automation";
	try {
    a.charAt(11);
	}catch (Exception e) {
		
		System.out.println(e.getMessage());
		
	}
	finally {
		System.out.println("Finally reached the end");
	}
	}
}
