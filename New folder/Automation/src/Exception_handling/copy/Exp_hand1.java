package Exception_handling.copy;

public class Exp_hand1 {

	public static void main(String[] args) {
	  int a=12;
	  int b=0;
	
	  try {
	  int c = a/b ;
	  }catch(Exception d) {
		  System.out.println(d.getMessage());
		  System.out.println(d.getCause());
	  }
	  
	  System.out.println("false");
	}
}
