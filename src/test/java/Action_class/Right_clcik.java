package Action_class;


import java.awt.AWTException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Right_clcik {

	public static void main(String[] args) throws InterruptedException, AWTException {
	           
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");
        
    
        Actions action = new Actions(driver);
        action.contextClick().perform();
        
      
  
	}

}
