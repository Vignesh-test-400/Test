package Testng_suite_parameterization;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class suite2 {


	@Test
	@BeforeTest
	public void test3() {
		System.out.println("**************brower Started successfully********************");
	}
	@Test
	@BeforeSuite
	public void test4() {
		System.out.println("test 4 executed successfully");
	}

}
