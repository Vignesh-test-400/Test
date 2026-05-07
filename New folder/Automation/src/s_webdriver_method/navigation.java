package s_webdriver_method;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class navigation {
	 
	
	public static void main (String[]args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();	
	driver.get("https://www.automationexercise.com");
	driver.navigate().to("https://www.automationexercise.com/login");
	driver.manage().window().maximize();
	
	Thread.sleep(3000);
	driver.navigate().back();
	Thread.sleep(3000);
	driver.navigate().forward();
	Thread.sleep(3000);
	driver.navigate().refresh();
	Thread.sleep(3000);
	driver.manage().window().minimize();
	Thread.sleep(3000);
	driver.close();
	
}
}
