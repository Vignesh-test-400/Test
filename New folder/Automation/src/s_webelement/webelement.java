package s_webelement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class webelement {

	public static void main(String[] args) throws InterruptedException {
		
	WebDriver driver = new ChromeDriver();	
	driver.get("https://www.automationexercise.com");
	driver.navigate().to("https://www.automationexercise.com/login");
	driver.manage().window().maximize();
	
	WebElement a=driver.findElement(By.xpath("//form[@method=\"POST\"]//following::input[@name=\"name\"]"));
	a.sendKeys("Admin");
    System.out.println(a.isEnabled());
    System.out.println(a.isDisplayed());
    System.out.println(a.getAttribute("value"));
    WebElement b = driver.findElement(By.xpath("//input[@name='email' and @data-qa=\"signup-email\"]"));
	b.sendKeys("Automation_own_vicky@gmail.com");
	 System.out.println(b.getTagName());
    WebElement c=driver.findElement(By.xpath("//button[text()='Signup']"));
    c.click();
    WebElement d = driver.findElement(By.xpath("//input[@id=\"newsletter\"]"));
	d.click();
	System.out.println(d.isSelected());
	System.out.println(d.getLocation());
	WebElement e = driver.findElement(By.xpath("(//input[@type='text'])[1]"));
	System.out.println(e.getAttribute("value"));
	WebElement f = driver.findElement(By.xpath("(//input[@type='text'])[1]"));
	f.clear();
	System.out.println(f.isDisplayed());
	Thread.sleep(5000);
	driver.close();
}
}
