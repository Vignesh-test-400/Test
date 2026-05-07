package s_webdriver_method;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class webdriver_method {

	public static void main(String[] args) {
		
	WebDriver driver = new ChromeDriver();	
	driver.get("https://www.automationexercise.com/login");
	System.out.println(driver.getWindowHandle());
	System.out.println(driver.getClass());
	System.out.println(driver.getTitle());
	System.out.println(driver.getCurrentUrl());
	System.out.println(driver.getPageSource());
	System.out.print(driver.getWindowHandle());
	driver.close();
 
	}
}
