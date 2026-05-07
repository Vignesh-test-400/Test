package s_upload;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class upload {

public static void main (String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://leafground.com/file.xhtml");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	WebElement a =driver.findElement(By.xpath("(//input[@type=\"file\"])[1]"));
	a.sendKeys("D:\\TESTING\\Automation testing\\praticle\\Test1.txt");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	WebElement b =driver.findElement(By.xpath("//span[text()='Download']"));
	b.click();

}
}
