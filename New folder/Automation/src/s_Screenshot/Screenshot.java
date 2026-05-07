package s_Screenshot;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot {

	
	public static void main (String[] args) throws Throwable {
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.automationexercise.com/");
		driver.navigate().to("https://www.automationexercise.com/login");
		driver.manage().window().maximize();
		
		TakesScreenshot a = (TakesScreenshot) driver;
		File b = a.getScreenshotAs(OutputType.FILE);
		File c = new File("D:\\TESTING\\Automation testing\\praticle\\testing.png");
	    FileHandler.copy(b, c);
		
		WebElement d=driver.findElement(By.xpath("(//div[@class=\"row\"])[1]"));
		File e = d.getScreenshotAs(OutputType.FILE);
		File f = new File("D:\\TESTING\\Automation testing\\praticle\\testing11.png");
		FileHandler.copy(e, f);
	    
		
	}
}
