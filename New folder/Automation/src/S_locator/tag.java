package S_locator;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class tag {
public static void main (String[] args) throws Throwable {
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.automationexercise.com/");
		driver.navigate().to("https://www.automationexercise.com/login");
		driver.manage().window().maximize();
		List<WebElement> a = driver.findElements(By.tagName("a"));
		System.out.println(a);
		driver.close();
}
}