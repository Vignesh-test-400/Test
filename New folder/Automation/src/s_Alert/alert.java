package s_Alert;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class alert {
	public static void main (String[] args) throws Throwable {
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://demoqa.com");
		driver.navigate().to("https://demoqa.com/alerts");
		driver.manage().window().maximize();
		
		WebElement a =driver.findElement(By.xpath("//button[@id=\"alertButton\"]"));
		a.click();
		driver.switchTo().alert().accept();
		Thread.sleep(5000);
		
		WebElement b1 =driver.findElement(By.xpath("//button[@id=\"confirmButton\"]"));
		b1.click();
		driver.switchTo().alert().accept();
		Thread.sleep(5000);
		
		WebElement c1 =driver.findElement(By.xpath("//button[@id=\"promtButton\"]"));
		c1.click();
		driver.switchTo().alert().sendKeys("Vignesh");
		driver.switchTo().alert().accept();
		Thread.sleep(5000);
	    
	}
}
