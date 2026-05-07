package Method;

public class method_return {
	public static void main(String[] args) {
		
	method_return b = new method_return();
	boolean result = b.CheckEvenOrOdd(101);
	System.out.println(result);
}		
	  public boolean CheckEvenOrOdd(int a) {
				
		  boolean result;
		  
			if ((a % 2)==0){
				result = true;
			} else {
				result = false;
			}
			
			return result;
	  }
	  }
			



