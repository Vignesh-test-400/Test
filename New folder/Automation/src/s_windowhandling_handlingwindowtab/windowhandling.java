package s_windowhandling_handlingwindowtab;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowhandling {public static void main (String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
	
	 String a = driver.getWindowHandle();
	 System.out.println(a);
     driver.findElement(By.xpath("//button[@onclick=\"newBrowserWindow()\"]")).click();
     Set<String> b = driver.getWindowHandles();
     System.out.println(b);
	
     for(String c:b) {
    	 if(!c.equals(a)) {
    		 driver.switchTo().window(c);
    		  Thread.sleep(5000);
    	 
    	     driver.manage().window().maximize();
    	     Thread.sleep(5000);
    	     driver.findElement(By.xpath("//input[@id=\"firstName\"]")).sendKeys("Vignesh");
    	     driver.close();
    	     Thread.sleep(5000);
    	 }
			
     }
    	      driver.switchTo().window(a);
			  driver.findElement(By.xpath("//input[@id=\"name\"]")).sendKeys("Vignesh");
			  Thread.sleep(5000);
}
}
