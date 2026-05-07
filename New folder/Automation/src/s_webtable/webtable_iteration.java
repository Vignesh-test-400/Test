package s_webtable;


	import java.time.Duration;
	import java.util.List;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class webtable_iteration {
		public static void main(String[] args) throws InterruptedException {
			
			WebDriver driver = new ChromeDriver();	
			driver.get("https://cosmocode.io/automation-practice-webtable");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		    List<WebElement> b =driver.findElements(By.xpath("//table[@id=\"countries\"]//tr"));
		    System.out.println(b.size());
		    List<WebElement> c =driver.findElements(By.xpath("//table[@id=\"countries\"]//tr[1]//td"));
		    System.out.println(c.size());
		
		    for (int i=0; i<=10;i++) {
		    	for (int j=0; j<=c.size();j++) {	    		
		    		String name=driver.findElement(By.xpath("//table[@id=\"countries\"]//tr["+i+"]//td["+j+"]")).getText();
		    		
		    		System.out.print(name);
		    	}
		    	System.out.println();
		    }
		   
		    
		    driver.close();
	}

}
