package methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class getTagname_method {

	public static void main(String[] args) throws InterruptedException {
		
		 System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");

	        
	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	    
	        driver.get("https://www.facebook.com/");
	        Thread.sleep(2000);
	        WebElement element = driver.findElement(By.name("login"));
	        System.out.println("text="+element.getText());
	        System.out.println("tagname="+element.getTagName());
	        driver.close();
	        
		
		
	}

}

//                 gettagname()
//--------------------------------------------------------
// This is used to fetch the tag of any web element
// it a no argument method whose return type is string

//                     example
//----------------------------------------------------------------------
//<a href='/login'> log in </a>
//        |
//    fetch tag
//          | 
//    getTagname