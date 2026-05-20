package FindElements_multiple_webElement;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;



public class practice_sendkeys_enum {

	public static void main(String[] args) {
		
        System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");

        
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

    
        driver.get("https://www.facebook.com/");
        driver.findElement(By.id("email")).sendKeys("wasimmsdgmail.com",Keys.TAB,"wasim1123",Keys.ENTER);
        
        

	}

}



// perform login to the application by identifying only email text feild 