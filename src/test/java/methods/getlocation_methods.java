package methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class getlocation_methods {

	public static void main(String[] args) {
		
		 System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");  
	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demowebshop.tricentis.com/electronics");
	        
	        
	        WebElement element = driver.findElement(By.xpath("(//div[@class='picture'])[1]"));
	        System.out.println(element.getSize());
	        System.out.println(element.getSize().getHeight());
	        System.out.println(element.getSize().getWidth());
	        
	        System.out.println(element.getLocation());
	        System.out.println(element.getLocation().getX());
	        System.out.println(element.getLocation().getY());
	        
	}
}
/*                      get_location methods
 * --------------------------------------------------------------------------------------------
 * this method is used to fetch the  X and Y dimension of the webelement that means location of the webelement 
 * it is no argument method whose retrun type is point class
 */
