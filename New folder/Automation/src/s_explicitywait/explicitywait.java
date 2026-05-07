package s_explicitywait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class explicitywait {
	public static void main (String[] args) throws Throwable {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://leafground.com/waits.xhtml;jsessionid=node012snlac41tvsi1iv9vttf4z44o568019.node0");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
        driver.findElement(By.xpath("(//button[@role=\"button\"])[1]")).click();
        
        WebDriverWait a = new WebDriverWait(driver, Duration.ofSeconds(30));
        a.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//span[text()=\"I am here\"]"))));
       WebElement c = driver.findElement(By.xpath("//span[text()=\"I am here\"]"));
       System.out.println(c.isDisplayed());
}
}
