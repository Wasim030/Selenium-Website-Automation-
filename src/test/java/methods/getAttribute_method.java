package methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class getAttribute_method {

	public static void main(String[] args) throws InterruptedException {
		
		 System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");

	        
	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	    
	        driver.get("https://www.facebook.com/");
	        Thread.sleep(2000);
	        WebElement element = driver.findElement(By.name("login"));
	        System.out.println("text="+element.getText());
	        System.out.println("tagname="+element.getTagName());
	        System.out.println("-----------------------------");
	        
	        System.out.println("value="+element.getAttribute("value"));
	        System.out.println("class="+element.getAttribute("class"));
	        System.out.println("name="+element.getAttribute("name"));
	        System.out.println("id="+element.getAttribute("id"));
	        System.out.println("data-testid="+element.getAttribute("data-testid"));
	        driver.quit();
	        
	        
		
		

	}

}
//                       getAttribute(string attributevalue)
//--------------------------------------------------------------------------------------------------
// this method is used to fetch the value of any attribute present in the web element
// it is a parameterized method which will accpted string type attribute and it will return string attribute value 
