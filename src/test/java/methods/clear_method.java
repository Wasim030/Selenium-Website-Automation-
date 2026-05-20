package methods;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class clear_method {

	public static void main(String[] args) throws InterruptedException {
		
		 System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");

	        
	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	    
	        driver.get("https://demowebshop.tricentis.com/electronics");
	        Thread.sleep(2000);
	        driver.findElement(By.name("q")).sendKeys("mobile");
	        Thread.sleep(2000);
	        driver.findElement(By.name("q")).clear();
	        Thread.sleep(3000);
		    driver.close();

	}

}
//                        clear()
//----------------------------------------------------------------
// This method is used to clear the data present in the text feild
// It is a no argument method whose return type is void 