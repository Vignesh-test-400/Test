package Testng_skipping;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Testng_skipping {
	WebDriver driver;
	@Test(priority = 0)
	public void openbrowser() {

		
		driver=new ChromeDriver();
		driver.get("https://www.automationexercise.com/api_list");
		driver.navigate().to("https://www.automationexercise.com/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
	}
	@Test(enabled = false)
	public void login() throws InterruptedException {
	 driver.findElement(By.xpath("//input[@data-qa=\"signup-name\"]")).sendKeys("Vignesh");
	 driver.findElement(By.xpath("//input[@data-qa=\"signup-email\"]")).sendKeys("Admin@1234546545");
	 Thread.sleep(1000);
	 driver.findElement(By.xpath("//button[text()='Signup']")).click();	
	 Thread.sleep(1000);
	}
	@Test(priority = 2)
	public void closebrowser() {
		
		driver.close();
}
}