package methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class isdiplayed_methods {
	
	public static void main(String[] args) {
		 System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");

	        
	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	    
	        driver.get("https://www.facebook.com/");
		
		WebElement element = driver.findElement(By.id("email"));
        System.out.println(element.isDisplayed());
     
		
	}

}                 //      is_displayed
//------------------------------------------------------------------------------
/*This method is used to check wheather the webelement is visible in the UI or not
 * It is a no argument method whose retrun type is boolean
 * if the element is visible it will return the true or else it will return flase  
 */