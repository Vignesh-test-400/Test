package full_code;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class Test1 {

	
    WebDriver driver;
	Properties fileb;
	XSSFWorkbook exefile2;
	XSSFSheet exefile3;
	public void browser() {
		
		driver = new ChromeDriver();
		driver.get("https://www.automationexercise.com/login");
		driver.manage().window().maximize();
     }
	
	
	public void file() throws IOException {
		
		File file = new File("C:\\Users\\my pc\\OneDrive\\Desktop\\hpom.properties");
		FileInputStream filea = new FileInputStream(file);
		fileb = new Properties();
		fileb.load(filea);
		
		System.out.println(fileb.getProperty("Name") + "" + fileb.getProperty("MAIL"));
		
	}
	
	public void signup() {
		
	 WebElement sname = driver.findElement(By.xpath("//*[@data-qa=\"signup-name\"]"));		
	 sname.sendKeys(fileb.getProperty("Name"));
	 WebElement smail = driver.findElement(By.xpath("//*[@data-qa=\"signup-email\"]"));
	 smail.sendKeys(fileb.getProperty("MAIL"));
	 driver.findElement(By.xpath("//*[@data-qa=\"signup-button\"]")).click();
	  
	}
	
	public void account_info() {
		
		driver.findElement(By.xpath("//*[@id=\"id_gender1\"]")).click();
		
		WebElement filec = driver.findElement(By.xpath("//*[@type=\"password\"]"));
		filec.sendKeys(fileb.getProperty("PWD"));
		
		WebElement day = driver.findElement(By.xpath("//*[@id=\"days\"]"));
		Select sec = new Select(day);
		sec.selectByIndex(3);
		
		WebElement day1 = driver.findElement(By.xpath("//*[@id=\"months\"]"));
		Select sec1 = new Select(day1);
		sec1.selectByContainsVisibleText("June");
		
		WebElement day2 = driver.findElement(By.xpath("//*[@id=\"years\"]"));
		Select sec2 = new Select(day2);
		sec2.selectByIndex(3);
		
		
		driver.findElement(By.xpath("//*[@name=\"newsletter\"]")).click();
		driver.findElement(By.xpath("//*[@name=\"optin\"]")).click();
		
	}
	
	public void excel() throws InvalidFormatException, IOException {
		
		File exefile = new File("C:\\Users\\my pc\\OneDrive\\Desktop\\Hpom.xlxs.xlsx");
		FileInputStream exefile1 = new FileInputStream(exefile);
		 exefile2 = new XSSFWorkbook(exefile1);
		 exefile3 = exefile2.getSheet("Address_info");
		
		
	}
	
	public void address_info() throws IOException {		
		
		XSSFRow r1 = exefile3.getRow(0);
		XSSFRow r2 = exefile3.getRow(1);
		XSSFRow r3 = exefile3.getRow(2);
		XSSFRow r4 = exefile3.getRow(3);
		XSSFRow r5 = exefile3.getRow(4);
		XSSFRow r6 = exefile3.getRow(5);
		XSSFRow r7 = exefile3.getRow(6);
		XSSFRow r8 = exefile3.getRow(7);
		XSSFRow r9 = exefile3.getRow(8);
		
		
		XSSFCell c1= r1.getCell(0);
		String fname =  c1.getStringCellValue();
	    driver.findElement(By.xpath("//*[@data-qa=\"first_name\"]")).sendKeys(fname);
	    
		XSSFCell c2= r2.getCell(0);
		String Lname =  c2.getStringCellValue();
		driver.findElement(By.xpath("//*[@data-qa=\"last_name\"]")).sendKeys(Lname);
		
		XSSFCell c3= r3.getCell(0);
		String com =  c3.getStringCellValue();
		driver.findElement(By.xpath("//*[@data-qa=\"company\"]")).sendKeys(com);
		
		XSSFCell c4= r4.getCell(0);
		String add1 =  c4.getStringCellValue();
		driver.findElement(By.xpath("//*[@data-qa=\"address\"]")).sendKeys(add1);
		
		XSSFCell c5= r5.getCell(0);
		String add2 =  c5.getStringCellValue();
		driver.findElement(By.xpath("//*[@data-qa=\"address2\"]")).sendKeys(add2);
		
		XSSFCell c6= r6.getCell(0);
		String state =  c6.getStringCellValue();
		driver.findElement(By.xpath("//*[@data-qa=\"state\"]")).sendKeys(state);
		
		XSSFCell c7= r7.getCell(0);
		String city =  c7.getStringCellValue();
		driver.findElement(By.xpath("//*[@data-qa=\"city\"]")).sendKeys(city);
		
		XSSFCell c8= r8.getCell(0);
		double zipc =  c8.getNumericCellValue();
		driver.findElement(By.xpath("//*[@data-qa=\"zipcode\"]")).sendKeys(String.valueOf(zipc));
		
		
		XSSFCell c9= r9.getCell(0);
		int Num =  (int) c9.getNumericCellValue();
		driver.findElement(By.xpath("//*[@data-qa=\"mobile_number\"]")).sendKeys(String.valueOf(Num));
		
		
		File ss =((TakesScreenshot)driver) .getScreenshotAs(OutputType.FILE);
		File s1 = new File("C:\\Users\\my pc\\OneDrive\\Desktop\\Hpom.png");
		FileHandler.copy(ss, s1);
	
	}
	
	public static void main (String [] args) throws IOException, InvalidFormatException {
		Test1 a = new Test1();
		a.browser();
		a.file();
		a.signup();
		a.account_info();
		a.excel();
		a.address_info();
		
	}
	
}
