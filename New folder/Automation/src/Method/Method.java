package Method;

public class Method {

public static void main(String[] args) {
	
	Method b = new Method();
	b.CheckEvenOrOdd(101);
}
	public void CheckEvenOrOdd(int a) {
		
		if ((a % 2)==0){
			System.out.println("Even number");
		} else {
			System.out.println("Odd number");
		}
	
}
}
