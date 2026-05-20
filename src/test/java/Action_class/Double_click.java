package Action_class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Double_click {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");
        
         Actions action = new Actions(driver);
         WebElement word = driver.findElement(By.name("q"));

         action.doubleClick(word).perform();
         Thread.sleep(2000);
         WebElement sentence= driver.findElement(By.xpath("//button[@type='submit']"));
         action.doubleClick(sentence).click().perform();
         

	}

}
