package Training;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class S_testing {

		public static void main(String[] args) {
					 
			
	   
	   WebDriver a = new EdgeDriver();

		a.get("https://automationexercise.com/login");
		
		WebElement name =a.findElement(By.xpath("//input[@name='name']"));
		name.sendKeys("Vicky");
		
		WebElement b =a.findElement(By.xpath("//input[@data-qa='signup-email']"));
		b.sendKeys("Vigneshram817@gmail.com");
		
		
		
		}
	}

