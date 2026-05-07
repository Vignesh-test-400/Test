package Testng_suite_parameterization;

import org.testng.annotations.Test;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class suite1 {


	@Test
	@AfterSuite
	public void test1() {
		System.out.println("test 1 executed successfully");
	}
	@Test
	@AfterTest
	public void test2() {
		System.out.println("*****************Brower executed successfully****************************");
	}
}

