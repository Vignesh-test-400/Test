package Testng_suite_before_after;


		import org.testng.annotations.Test;
		import org.testng.annotations.BeforeMethod;
		import org.testng.annotations.AfterMethod;
		import org.testng.annotations.BeforeClass;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.chrome.ChromeDriver;
		import org.testng.annotations.AfterClass;
		import org.testng.annotations.BeforeTest;
		import org.testng.annotations.AfterTest;
		import org.testng.annotations.BeforeSuite;
		import org.testng.annotations.AfterSuite;

		public class suite11 {
			  
		    public WebDriver driver;

		    @BeforeSuite
		    public void beforeSuite() {
		        System.out.println("BeforeSuite: Set up system properties");
		    }

		    @BeforeTest
		    public void beforeTest() {
		        System.out.println("BeforeTest: Runs before any test method in this suite");
		    }

		    @BeforeClass
		    public void beforeClass() {
		        System.out.println("BeforeClass: Runs before any method in the class");
		    }

		    @BeforeMethod
		    public void beforeMethod() {
		        System.out.println("BeforeMethod: Runs before each test method");
		        driver = new ChromeDriver(); 
		        driver.manage().window().maximize();
		        driver.get("https://www.google.com");
		    }

		    @Test
		    public void test1() {
		        System.out.println("Test1: Running test 1");
		        System.out.println("Title: " + driver.getTitle());
		    }

		    @Test
		    public void test2() {
		        System.out.println("Test2: Running test 2");
		        System.out.println("Current URL: " + driver.getCurrentUrl());
		    }

		    @AfterMethod
		    public void afterMethod() {
		        System.out.println("AfterMethod: Runs after each test method");
		        if (driver != null) {
		            driver.quit();
		        }
		    }

		    @AfterClass
		    public void afterClass() {
		        System.out.println("AfterClass: Runs after all test methods in the class");
		    }

		    @AfterTest
		    public void afterTest() {
		        System.out.println("AfterTest: Runs after all tests in this suite");
		    }

		    @AfterSuite
		    public void afterSuite() {
		        System.out.println("AfterSuite: Clean up activities after the test suite");
		    }
		}