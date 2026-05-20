package methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class getsize_methods {
	 public static void main(String[] args) {
		 
		 System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");  
	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demowebshop.tricentis.com/electronics");
	        
	        
	        WebElement element = driver.findElement(By.xpath("(//div[@class='picture'])[1]"));
	        System.out.println(element.getSize());
	        System.out.println(element.getSize().getHeight());
	        System.out.println(element.getSize().getWidth());
	        
		
	}

}
/*                         get_size method
 * -----------------------------------------------------------------------------------------
 * This method is used to fetch the size of webelement that means height and width of the web Element 
 *  it is a no argument method whosse retrun type is dimension class
 */

