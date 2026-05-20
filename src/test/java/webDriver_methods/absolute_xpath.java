package webDriver_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class absolute_xpath {

	public static void main(String[] args) throws InterruptedException  {
		
System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");

        
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

    
        driver.get("https://www.facebook.com/");
        driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/form/div[1]/div[1]/input")).sendKeys("wasim@123");
        driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/form/div[1]/div[2]/div[1]/input")).sendKeys("wasim@123");
        Thread.sleep(5000);
     driver.quit();   
	}

}

//drawbacks of xpath locator

// it is a time consuming process 
// chances of mistake will more 
// it is more complex as compare to relative xpath 
// if re-skining of the websites as been done ,again we have to write all the xpath ( changing the complete UI design is xpath) 


 