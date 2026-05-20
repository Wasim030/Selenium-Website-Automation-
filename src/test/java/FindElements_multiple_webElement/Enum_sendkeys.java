package FindElements_multiple_webElement;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;

public class Enum_sendkeys {

	public static void main(String[] args) {
		
        System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");

        
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");
        driver.findElement(By.name("q")).sendKeys("s25 ultra mobile",Keys.ENTER);
        
     
        

	}

}


//                              Click()
//-------------------------------------------------------
// This method is used to click on any webelement present in the web page 
// it is a no arugument method ,whose return type is void 

//                          Sendkeys methods()
//---------------------------------------------------------
// This method is used to enter the data into the text fields 
// it is a parameterized method which will accpect string type arugument or keys Enum

//                          Enum
//-------------------------------------------------------
// it is a one of the template present in the java and selenium 
// it is used to store the constant that means static final varabile 
// keys Enum , we ca only use in the sendkeys methods
// it not accept the alpahate letters

//                          example
//----------------------------------------------------
// driver.findelement(by.name("q")).sendkeys("mobile",keys.Enter);

//                           Note
//---------------------------------------------------
// perform login to the application by identifying only email text feild 

