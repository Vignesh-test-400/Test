 package s_dropdown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import s_webelement.webelement;

public class drop_down {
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
	    
	    WebElement d= driver.findElement(By.xpath("//select[@id=\"days\"]"));    
	    Select a1 = new Select(d);
	    a1.selectByIndex(2);
	    List<WebElement> data =a1.getOptions();
	   
	    for(WebElement s1:data) {
		  System.out.println(s1.getText());
	    }
	    
	    WebElement e= driver.findElement(By.xpath("//select[@id=\"months\"]"));    
	    Select b1 = new Select(e);
	    b1.selectByVisibleText("May");
	    WebElement data2 = b1.getFirstSelectedOption();
	    System.out.println(data2.getText());
	    
	    WebElement f= driver.findElement(By.xpath("//select[@id=\"years\"]"));    
	    Select c1 = new Select(f);
	    c1.selectByValue("2020");
	    Thread.sleep(5000);
	    driver.close();
}
}