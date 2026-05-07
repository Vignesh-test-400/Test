package s_iframe;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class iframe {

	public static void main (String[] args) throws InterruptedException{
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.globalsqa.com/demo-site/frames-and-windows/#iFrame");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		Thread.sleep(5000);
		
		 driver.switchTo().frame("globalSqa");
		 driver.findElement(By.xpath("//img[@alt='GlobalSQA']")).click(); 
		
		

		
		
	}
}
