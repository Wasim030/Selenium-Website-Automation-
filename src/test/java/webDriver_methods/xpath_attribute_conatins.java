package webDriver_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath_attribute_conatins {

	public static void main(String[] args) throws InterruptedException {
		
System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");

        
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.instagram.com/");
        Thread.sleep(3000);
        
        driver.findElement(By.xpath("//input[contains(@aria-label,'Phone number, username, or email')]")).sendKeys("wasim@gmail.com");
        driver.findElement(By.xpath("//input[contains(@type,'word')]")).sendKeys("wasim123");
        driver.findElement(By.xpath("//div[contains(text(),'Log in')]")).click();// Assigning the new local variable using (ctrl +1 ) 
        Thread.sleep(3000);
        driver.quit();
        
        // we assign the print statement using ctrl + space button 
			
		}
        
	}




//linkText and partial linkText  both only work for any web link element 
//xpath linkText and xpath partial linkText both work for any web element and link web element

//                              syntax

// tagName[contains(@attributeName,'attribute value')] 
// tagName[contains(text(),'value')] 
// it will work both the full text (class="abc_def_ghi_jkl") and partial text web element (class="_abc_")


//                       Contains function 
// it is one of the function provide by xpath which help us to find xpath by using partial value or partial text