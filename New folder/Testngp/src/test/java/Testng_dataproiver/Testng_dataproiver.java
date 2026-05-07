package Testng_dataproiver;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Testng_dataproiver {


	@Test(dataProvider = "test")
	public void data(String name, String login) {
		
		System.out.print(name);
		System.out.print(login);
		
	}
	
	
	@DataProvider(name = "test")
	public Object[][] value(){
		
		Object[][] a = new Object[2][2];
		
		a[0][0]= "vignesh";
		a[0][1]= "vignesh@gmail.com";
		a[1][0]= "vigneshram";
		a[1][1]= "vigneshram@gmail.com";
		
		
		return a;
		
	}	
		
}

