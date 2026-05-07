package Inhertiance;

public class Multi_3 extends Multi_2 {
	public void Child() {
		System.out.println("children");
	}
	
	public static void main(String[] args) {
		
		Multi_3 a = new Multi_3();
		
		a.Child();
		a.parent();
		a.grandparent();
		
	}
}

