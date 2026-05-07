package S_locator;


	
	import org.openqa.selenium.By;
	import org.openqa.selenium.By.ByXPath;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

	public class absolute_realtive_xpath {

		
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
		    Thread.sleep(5000);
		    driver.close();
		    
		    WebDriver driver1= new EdgeDriver();
		    driver1.get("https://www.automationexercise.com/");
			driver1.navigate().to("https://www.automationexercise.com/login");
			driver1.manage().window().maximize();
			WebElement a1=driver1.findElement(By.xpath("//form[@method=\"POST\"]//following::input[@name=\"name\"]"));
			a1.sendKeys("Admin");
			WebElement b1 = driver1.findElement(By.xpath("//input[@name='email' and @data-qa=\"signup-email\"]"));
			b1.sendKeys("Automation_own_vicky@gmail.com");
		    Thread.sleep(5000);
		    WebElement c1=driver1.findElement(By.xpath("//button[text()='Signup']"));
		    c1.click();
		    Thread.sleep(5000);
		    driver1.close();
		    
		}
	}

