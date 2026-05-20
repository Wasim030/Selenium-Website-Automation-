package methods;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class submit_methods {

	

	public static void main(String[] args) throws InterruptedException {
	
		 System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");

	        
	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	    
	        driver.get("https://www.facebook.com/");
	        Thread.sleep(2000);
	        
	        driver.findElement(By.name("email")).sendKeys("wasim@gmail.com");
	        driver.findElement(By.id("pass")).sendKeys("wasim@123");
	        
	        driver.findElement(By.name("login")).submit();
	        
	   
	        
	        
			
	    
	}

}
 

//                      Submit method
//----------------------------------------------------------------
// Submit method is used to click on button or submit the form(login form or student apllication form)
// By this method we can click on button which is having an attribute (type='submit') and that button should be present inside the form tag

//                       example
//-----------------------------------------------------------------
//  driver.findElement(By.name("q")).sendKeys("mobile");
//  Thread.sleep(2000);
//  driver.findElement(By.name("q")).submit();
//  driver.close();


// Any button which is not present inside the form tag and we will try to use submit method then it will throw the exception(unsupported operation method)