
package Constructor;

public class Constructor2 {

	String name;
	int k;
	
	Constructor2(String n, int i) {
		this.name = n;
		this.k = i;
		System.out.println(n+i);
	}
	public static void main(String[] args) {
		Constructor2 a = new Constructor2("Vignesh",10);
		System.out.println(a.name);
		System.out.println(a.k);
		
}
}