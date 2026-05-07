package s_css;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class css {
	public static void main (String[] args) throws Throwable {
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.automationexercise.com/");
		driver.navigate().to("https://www.automationexercise.com/login");
		driver.manage().window().maximize();
		   WebElement a=driver.findElement(By.xpath("//input[@name='name']"));
		    a.sendKeys("Admin");
		    WebElement b=driver.findElement(By.xpath("(//input[@name=\"email\"])[2]"));
		    b.sendKeys("Automation_own_vicky@gmail.com");
		    Thread.sleep(5000);
		    WebElement c=driver.findElement(By.xpath("/html/body/section/div/div/div[3]/div/form/button"));
		    c.click();
		    
		    // id declare by # and name declare by .
		    
		    WebElement d =  driver.findElement(By.cssSelector("#name"));
		    d.clear();
}
}