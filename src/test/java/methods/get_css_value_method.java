package methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class get_css_value_method {
	
	 public static void main(String[] args) {
		
		 System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");  
	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demowebshop.tricentis.com/electronics");
	        
	        WebElement element = driver.findElement(By.xpath("(//div[@class='picture'])[1]"));
	        System.out.println(element.getCssValue("backgound.color"));
	        System.out.println(element.getCssValue("border"));
	}

}

/*                  get Css value
 * ----------------------------------------------
 * This method is used to fetcht he css property of  any webelement 
 * it is a parameterized method which will accpet string type css property name
 * it wil return string type css property value
 */

