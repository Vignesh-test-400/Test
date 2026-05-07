package s_webtable;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import s_webelement.webelement;

public class webtable {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();	
		driver.get("https://cosmocode.io/automation-practice-webtable");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	    List<WebElement> a =driver.findElements(By.xpath("//table[@id=\"countries\"]//tr"));
	    System.out.println(a.size());
	    List<WebElement> b =driver.findElements(By.xpath("//table[@id=\"countries\"]//tr[4]"));
	    for(WebElement s:b) {
	    	  System.out.println(s.getText());
	    }
	    List<WebElement> c =driver.findElements(By.xpath("//table[@id=\"countries\"]//td[4]"));
	    for(WebElement s1:c) {
	    	  System.out.println(s1.getText());
	    }
	   
	    
	    
	    driver.close();
}
}