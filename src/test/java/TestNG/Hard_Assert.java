package TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Hard_Assert {
	@Test()
	public void LoginDWS() {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demowebshop.tricentis.com/electronics");
		
		Assert.assertEquals(driver.getTitle(), "Demo Web Shop. Electronics","Valdation welcome page......");
		driver.findElement(By.linkText("Log in")).click();
		
		Assert.assertEquals(driver.getCurrentUrl().contains("login"),true,"validating login pase..");
		Assert.assertEquals(driver.findElement(By.id("Email")).isEnabled(),true);
		driver.findElement(By.id("Email")).sendKeys("wasimmsd030@gmail.com");
		
		Assert.assertEquals(driver.findElement(By.id("Password")).isEnabled(),true);
		driver.findElement(By.id("Password")).sendKeys("wasim@030");
	
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		
		WebElement element = driver.findElement(By.xpath("(//a[@class='account'])[1]"));
		Assert.assertEquals(element.getText(),"wasimmsd030@gmail.com", "validating Successfully Login");
		
		driver.findElement(By.linkText("Log out")).click();
		driver.quit();
		
	}
}
