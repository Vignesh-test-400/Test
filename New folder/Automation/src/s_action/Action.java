package s_action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Action {
	public static void main (String[] args) throws Throwable {
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://vinothqaacademy.com/mouse-event/");
		driver.manage().window().maximize();
		WebElement a=driver.findElement(By.xpath("//button[text()=\"Right Click Me\"]")); 
		Actions exe = new Actions(driver);
		exe.contextClick(a).perform();
		Thread.sleep(3000);
		driver.get("https://vinothqaacademy.com/mouse-event/");
		
		
		WebElement b=driver.findElement(By.xpath("//button[text()=\"Double Click Me\"]")); 
		Actions exe1 = new Actions(driver);
		exe1.doubleClick(b).perform();
		
		
		WebElement c=driver.findElement(By.xpath("//div[@id=\"draggableElement\"]")); 
		WebElement d=driver.findElement(By.xpath("//div[@id=\"droppableElement\"]")); 
		Actions exe2 = new Actions(driver);
		exe2.dragAndDrop(c, d).perform();
		
		
	
		
		WebElement e=driver.findElement(By.xpath("(//i[@class=\"fab fa-linkedin\"])[2]")); 
		Actions exe3 = new Actions(driver);
		exe3.moveToElement(e).click(e).build().perform();
		
		/*
		 * WebElement f=driver.findElement(By.
		 * xpath("(//p[text()=\"Move the mouse over the text box:\"]")); WebElement
		 * g=driver.findElement(By.xpath("//input[@id=\"textbox\"]")); Actions exe4 =
		 * new Actions(driver);
		 */
	
}
}