package Constructor;

public class Constructor1 {

	Constructor1(String n, int i) {
		System.out.println(n+i);
	}
	public static void main(String[] args) {
		Constructor1 a = new Constructor1("Vignesh",10);
		Constructor1 a1 = new Constructor1("Vignesh",11);
		Constructor1 a2 = new Constructor1("Vignesh",12);
		Constructor1 a3 = new Constructor1("Vignesh",13);
	}
}
