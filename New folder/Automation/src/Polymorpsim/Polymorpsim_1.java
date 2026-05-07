package Polymorpsim;

public class Polymorpsim_1 {

	   public void first(int a, int b, int c) {
		   System.out.println(a+b+c);
	   }
	   public void first(int a, int b) {
		   System.out.println(a-b);
	   }
	   
	   
	
	public static void main(String[] args) {
		Polymorpsim_1 a=new Polymorpsim_1();
		a.first(2, 5, 6);
		a.first(2, 5);
		
	}
	
}	
