package Inhertiance;

public class Hierarchie_3 extends Hierarchie_1 {
	public void child2() {
		System.out.println("parent67890");
	}
	
	public static void main(String[] args) {
		Hierarchie_3 a = new Hierarchie_3();
		a.child2();
		a.parent();
		
		Hierarchie_2 b = new Hierarchie_2();
		b.child1();
		a.parent();
	
		
		
	}
}


