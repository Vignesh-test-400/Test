package Testng_suite_parameterization;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class suite3_parameterization {

	WebDriver driver;
	@Test(priority = 0 )
	public void openbrowser() {

		
		driver=new ChromeDriver();
		driver.get("https://www.automationexercise.com/api_list");
		driver.navigate().to("https://www.automationexercise.com/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
	}
		@Test(priority = 1)
		@Parameters({"name1","email1"})
		public void login(String name, String email ) throws InterruptedException {
		 driver.findElement(By.xpath("//input[@data-qa=\"signup-name\"]")).sendKeys(name);
		 driver.findElement(By.xpath("//input[@data-qa=\"signup-email\"]")).sendKeys(email);
		 Thread.sleep(1000);
		 
}
}

