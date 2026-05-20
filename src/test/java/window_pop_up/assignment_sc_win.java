package window_pop_up;


import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;

public class assignment_sc_win {
	
	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
		 ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.flipkart.com/");
	        
	        driver.findElement(By.name("q")).sendKeys("mobile",Keys.ENTER);
	        
	        for (int i = 1; i <=6; i++) {
				
	        driver.findElement(By.xpath("(//div[@class='_75nlfW'])["+i+"]")).click();
	        }
	        String parentwindowID = driver.getWindowHandle();
	        Set<String> allwindowIDs = driver.getWindowHandles();
	        allwindowIDs.remove(parentwindowID);
	        
	        for (String window : allwindowIDs) {
	        	driver.switchTo().window(window);
	        	Thread.sleep(3000);
	        	
	        	if (driver.getTitle().contains(parentwindowID)) {
					
				} else {
					System.out.println(driver.getTitle());
					driver.close();

				}
				
			}
	        
            
	        
	}

}
