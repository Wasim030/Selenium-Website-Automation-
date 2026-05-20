package methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class getrect_methods {
	
	 public static void main(String[] args) {
		 
		 System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");  
	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demowebshop.tricentis.com/electronics");
	        
	        WebElement element = driver.findElement(By.xpath("(//div[@class='picture'])[1]"));
	        System.out.println(element.getRect().getHeight());
	        System.out.println(element.getRect().getWidth());
	        System.out.println(element.getRect().getX());
	        System.out.println(element.getRect().getY());
		
	}

}
/* this method is used to fetch the size and location of the webelement
 * it is a no argument type is package class
 * In rectangle class, to string method of object is not override
 */