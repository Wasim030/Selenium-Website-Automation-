package FindElements_multiple_webElement;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class findelements_logical {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/electronics");
        driver.findElement(By.linkText("Register")).click();
        
         List<WebElement> textfields = driver.findElements(By.xpath("//input[@type='text' or @type='password']"));
         System.out.println("Total number of textfields:"+ textfields.size());
         System.out.println();
         
         int count=0;
         for (WebElement textfield : textfields) {
        	 textfield.sendKeys("wasim"+ ++count);
        	 Thread.sleep(1000);
		}
         
        List<WebElement> Radios = driver.findElements(By.xpath("//input[@type='radio']"));
        System.out.println("Total number of Radio:"  + Radios.size());
        System.out.println();
        for (WebElement radio : Radios) {
        	radio.click();  
        	Thread.sleep(2000);
			
		}
        driver.close();
	}

}
//                             xpath by logical operation
//--------------------------------------------------------------------------------
// Int he xpath logical operator is used to write the xpath in multipe attruibute at a time

//                [ we can use two logical operation 
//-------------------------------------------------------------
//                  1. AND ( both attribute should be present)
//                  2. OR (  any one attribute should be present )

//                    example
//----------------------------------------------
//         //tagename[@attributeName='attributevalue' And @attributevalue='attributevalue'] 
//         //tagename[@attributeName='attributevalue' OR @attributevalue='attributevalue'] 

//                 how to find svg tag [stands for scalable graphics]
//---------------------------------------------------------------------------
//developer will use svg tag to  display the icons on the web page 
// but this svg tag we cannot find directly by using [tagname]
// for svg tag , we have the follow different syntax

//                         example
//-------------------------------------------------------
// [name()='tagname']                                  \
// [name()='svg and @attributename='attributevalue']   / path for svg tag


//                           web element methods
//---------------------------------------------------------------------
//                  * clcik()                                -----------> void 
//                  * sendkeys (string arg/keys enum)        -----------> void
//                  * clear()                                -----------> void
//                  * submit()                               -----------> void
//                  * get text()                             -----------> string
//                  * get tagname()                          -----------> string
//                  * get attribute (string attributename)  ------------> string
//                  * get cssvalue (string cssproperty)      -----------> string
//                  * get size()                             -----------> dimension
//                  * get location()                         -----------> point
//                  * get rect()                             -----------> rectangle
//                  * is-Display                             -----------> boolean
//                  * is-Enabled                             -----------> boolean
//                  * is-selected                             ----------> boolean
//                  * Findelement(By class)                   ----------> webElement
//                  * Findelements(By class)                   ---------> list,weElement>
//                  * get screenshotAs(^ infinity)             --------->  X


//                             Hierachy of webelement
//---------------------------------------------------------------------------
//