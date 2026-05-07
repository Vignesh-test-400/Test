package s_explicitywait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class explicitywait2 {
public static void main (String[] args) throws Throwable {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://leafground.com/waits.xhtml;jsessionid=node012snlac41tvsi1iv9vttf4z44o568019.node0");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
        WebElement b = driver.findElement(By.xpath("(//button[@type=\"submit\"])[6]"));
        b.click();
        

        
        
        
	   WebDriverWait a = new WebDriverWait(driver, Duration.ofSeconds(30));
	   a.until(ExpectedConditions.textToBe(By.xpath("//h5[text()=\"Wait for Text Change (1 - 10 Sec)\"]//following::button[2]/span"), "Did you notice?"));
	   System.out.println("change completed");
}
}