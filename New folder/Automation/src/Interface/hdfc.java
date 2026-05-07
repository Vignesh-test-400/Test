package Interface;

public class hdfc implements Atm , cmd {

	@Override
	public void pin() {
		// TODO Auto-generated method stub
		System.out.println("Enter the pin ");
	}

	@Override
	public void cash() {
		// TODO Auto-generated method stub
		System.out.println("Enter the cash amount");
	}

	@Override
	public void on() {
		// TODO Auto-generated method stub
		System.out.println("turn on ");
	}

	@Override
	public void off() {
		// TODO Auto-generated method stub
		System.out.println("turn off ");
	}
	
	public static void main(String[] args) {
		cmd a= new hdfc();
		
		Atm b= new hdfc();
		
		a.cash();
		a.pin();
	
		
		b.off();
		b.on();
	}
	
	
}
