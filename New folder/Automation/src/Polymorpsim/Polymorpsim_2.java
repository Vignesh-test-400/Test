package Polymorpsim;

public class Polymorpsim_2 {
	   public void first(int a, int n) {
		   System.out.println(a+n);
	   }
	   public void first(byte c, int d) {
		   System.out.println(c-d);
	   }
	   
	
	public static void main(String[] args) {
		Polymorpsim_2 e=new Polymorpsim_2();
		e.first(10, 20);
		e.first((byte)15, 58);
	}
}
