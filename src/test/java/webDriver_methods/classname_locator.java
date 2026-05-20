package webDriver_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class classname_locator {

    public static void main(String[] args) throws InterruptedException {
        
        System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");

        
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

    
        driver.get("https://www.facebook.com/");
        Thread.sleep(2000);

      
        driver.findElement(By.cssSelector("[name=email]")).sendKeys("wasim@123");
        Thread.sleep(2000);
        

       
        driver.quit();
    }
}
