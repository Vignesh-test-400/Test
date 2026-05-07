package s_explicitywait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class explicitywait1 {

	public static void main (String[] args) throws Throwable {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://leafground.com/waits.xhtml;jsessionid=node012snlac41tvsi1iv9vttf4z44o568019.node0");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
        WebElement b = driver.findElement(By.xpath("(//button[@type=\"submit\"])[2]"));
        b.click();
        
		
		  WebDriverWait a = new WebDriverWait(driver, Duration.ofSeconds(60));
		  a.until(ExpectedConditions.invisibilityOf(driver.findElement(By.xpath("//span[text()='I am about to hide']")))); 
		  
		  //As expected it show throw no such element
		  WebElement c =driver.findElement(By.xpath("//span[text()='I am about to hide']"));
		  System.out.println(c.isDisplayed());
		 
	
}
}