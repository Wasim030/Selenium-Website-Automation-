package methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class isenabled_methods {
	
	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");

        
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

    
        driver.get("https://www.facebook.com/");
        
        WebElement element = driver.findElement(By.id("email"));
        System.out.println(element.isEnabled());
     
	}
 
}
/*                            is_enabled
 * ------------------------------------------------------- 
 * This is method is used to check wheather the webelement is enabled or disabled
 * it is a no argument method whose return type is boolean 
 * it the element is enable it will retrun true or else false
 */