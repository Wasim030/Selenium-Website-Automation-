package javascript_Exetuion;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class javascript_Scroll_argument_opeartion {

	public static void main(String[] args) {
		
		 System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe"); 
	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.zomato.com/india");
	        
	        WebElement element = driver.findElement(By.xpath("//h5[text()='Madurai Restaurants']"));
	        
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeAsyncScript("arguments[0].scrollIntoView(true);", element);

	        

	        
	        
	        
	        

	}

}
