package window_pop_up;

import java.util.NoSuchElementException;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowHandle_addd_to_card {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
		 ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.flipkart.com/");
	        
	        driver.findElement(By.name("q")).sendKeys("mobile",Keys.ENTER);
	        driver.findElement(By.xpath("(//a[@class='CGtC98'])[1]")).click();
	        
	        String pwid = driver.getWindowHandle();
	        
	        Set<String> allwindowid = driver.getWindowHandles();
	        Thread.sleep(3000);
	        
	        for (String cid : allwindowid) {
	        	
	        	if (cid.equals(pwid)) {
	        		continue;
					
				} else {
					driver.switchTo().window(cid);
					
					try {
						driver.findElement(By.xpath("//*[name()='svg' and @class='KRzcNw' ]")).click(); // if any tag having svg we have to do this method for finding the path 
						
						
						
					} catch (NoSuchElementException e) {
						driver.findElement(By.xpath("//button[text()='Add to card']")).click();
						
						
					
					}finally {
						System.out.println(driver.getTitle());
						driver.close();
						
					}	

				}
				
			}
	}

}
 

/*                   try and catch block operation 
 * ----------------------------------------------------------------------------
 * we have to search any mobile and trigger to add card 
 * At the time we have to click the icon button to add the mobile but we have throw the exception because of NoSuchElement Exception 
 * when we get this exception ,we should do for try and catch block 
 * In that try and catch block ,which exception will occure that could be writte inside the try block after that we perform the catch to do either this button or icon will click and add the card 
 * 
 */
