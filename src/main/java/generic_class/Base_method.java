package generic_class;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class Base_method {
	
	public WebDriver driver;
	@Parameters("browser")
	@BeforeClass(alwaysRun = true)
	public void LaunchBrowser(String browser) {
		
		if (browser.equals("Chrome")) {
			driver = new ChromeDriver();
		}
		
		if (browser.equals("firefox")) {
			driver = new FirefoxDriver();
		}
		
		if (browser.equals("edge")) {
			driver = new EdgeDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demowebshop.tricentis.com/");
		
	}
	
	@BeforeMethod(alwaysRun = true)
	public void logintoDWS() throws InterruptedException {

		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("villuvikram28@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("vikram@123");
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		Thread.sleep(2000);
		
		
	}
	@AfterMethod(alwaysRun = true)
	public void closeBrowseer() {
		driver.quit();
	}
}

