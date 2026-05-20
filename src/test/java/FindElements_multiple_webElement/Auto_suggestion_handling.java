package FindElements_multiple_webElement;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Auto_suggestion_handling {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com/");
        driver.findElement(By.id("APjFqb")).sendKeys("selenium");
        Thread.sleep(2000);
        
        List<WebElement> suggestions = driver.findElements(By.xpath("//div[@class='wM6W7d']"));
        System.out.println("Total number of suggestion:"+suggestions.size());
        
        for (WebElement suggestion : suggestions) {
        	System.out.println(suggestion.getText());
        	if (suggestion.getText().equals("selenium training in chennai")) {
        		suggestion.click();
        		break;
				
			}
		}
 	}

}



// In any website, if will search anything some sugeestion will come automatically that is called as Auto suggestion
// Auto suggestion handling means we have to find all the suggestion and we have to perform the action 
// we can handle the auto sugeestion by using FindElements methods





































