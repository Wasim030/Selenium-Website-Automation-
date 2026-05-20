package methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class isselected_methods {
	
	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");

        
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

    
        driver.get("https://demowebshop.tricentis.com/electronics");
        

		WebElement element = driver.findElement(By.id("small-searchterms"));
        System.out.println(element.isSelected());
     
	}

}
/*            isSelected()
 * ----------------------------------------------------
 * This method is used to check the  wheather the ratio button or check box is selected or not 
 * it is no argument method whose retrun type is boolean
 * it the rato button or check box is selected it will return the true or else false 
 * 
 */
