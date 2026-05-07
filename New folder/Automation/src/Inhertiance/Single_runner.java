package Inhertiance;

public class Single_runner {
	public static void main(String[] args) {
		
	Single_child c =new Single_child();
	c.child();
	System.out.println(c.b);
	
	Single_child d =new Single_child();
	d.parent();
	System.out.println(d.a);
		 
	}
}
