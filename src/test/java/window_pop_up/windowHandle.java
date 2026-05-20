package window_pop_up;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowHandle {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
		 ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.flipkart.com/");
	        
	        driver.findElement(By.name("q")).sendKeys("mobile",Keys.ENTER);
	        driver.findElement(By.xpath("(//a[@class='CGtC98'])[1]")).click();
	        
	        String pwid = driver.getWindowHandle();
	        
	        Set<String> allwindowid = driver.getWindowHandles();
	        
	        allwindowid.remove(pwid);
	        
	        System.out.println(driver.getTitle());
	        
	        for (String cid : allwindowid) {
				driver.switchTo().window(cid);
				System.out.println(driver.getTitle());
				Thread.sleep(2000);
				driver.close();
				
			}
	        
	        driver.switchTo().window(pwid);
	        System.out.println(driver.getTitle());
	        driver.close();   // or using driver.quit(it will close all the server )because of only one parent window present 
	        
	        
	}

}
/* 
 */
