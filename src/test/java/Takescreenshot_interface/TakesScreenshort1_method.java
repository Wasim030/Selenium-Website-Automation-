package Takescreenshot_interface;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class TakesScreenshort1_method {

	public static void main(String[] args) throws IOException {
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
		 ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.flipkart.com/");
	       
	       // screenshot of header
	       WebElement header = driver.findElement(By.xpath("//header[@class='_3EOQ5Q']"));
	       File scr = header.getScreenshotAs(OutputType.FILE);
	       File dest = new File("./src/test/resources/screenshots/header.png");
	       FileHandler.copy(scr, dest);
	       
	       //screenshot of tabs
	       WebElement tabs = driver.findElement(By.xpath("//div[contains(@class,'_3sdu8W ')]"));
	       File scr1 = tabs.getScreenshotAs(OutputType.FILE);
	       File dest1 = new File("./src/test/resources/screenshots/tabs.png");
	       FileHandler.copy(scr1, dest1);
	       
	       // search for mobile
	       driver.findElement(By.name("q")).sendKeys("mobile",Keys.ENTER);
	       
	       
	       // screenshot for 1st mobile
	       WebElement mobile = driver.findElement(By.xpath("(//a[@class='CGtC98'])[1]")); // it is used to find one by one (//a[@class='CGtC98'])[1]
	       File scr2 = mobile.getScreenshotAs(OutputType.FILE);
	       File dest2 = new File("./src/test/resources/screenshots/mobile.png");
	       FileHandler.copy(scr2, dest2);     
	       
	}
}
