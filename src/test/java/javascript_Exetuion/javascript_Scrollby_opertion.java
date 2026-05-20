package javascript_Exetuion;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;

public class javascript_Scrollby_opertion {

	public static void main(String[] args) throws InterruptedException {
		
		 System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe"); 
	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demowebshop.tricentis.com/electronics");
	        
	      // Type cast the driver into javascriptExecutor interface
	     JavascriptExecutor js = (JavascriptExecutor) driver;
	     
	     //call the js method into javascriptExecutor the opertion
	     js.executeScript("window.scrollBy(0,200)");
	     Thread.sleep(300);
	     js.executeScript("window.scrollBy(0,200)");
	     Thread.sleep(300);
	     js.executeScript("window.scrollBy(0,-300)");
	
	}

}
