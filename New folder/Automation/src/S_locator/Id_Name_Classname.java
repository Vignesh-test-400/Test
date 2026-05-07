package S_locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Id_Name_Classname {

	
	public static void main (String[] args) throws Throwable {
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.automationexercise.com/");
		driver.navigate().to("https://www.automationexercise.com/login");
		driver.manage().window().maximize();
	    WebElement a=driver.findElement(By.name("name"));
	    a.sendKeys("vignesh");
}
}