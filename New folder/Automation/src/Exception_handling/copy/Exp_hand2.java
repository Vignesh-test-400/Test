package Exception_handling.copy;

public class Exp_hand2 {

	public static void main(String[] args) {
		
	
	String a="automation";
	try {
    a.charAt(10);
	}catch (Exception e) {
		
		System.out.println(e.getMessage());
		
	}
	
	System.out.println("false");
}
	
}
