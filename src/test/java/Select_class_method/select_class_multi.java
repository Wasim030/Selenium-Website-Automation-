package Select_class_method;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class select_class_multi {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://selenium08.blogspot.com/2019/11/dropdown.html");
         
        WebElement element = driver.findElement(By.name("country"));
        Select sel = new Select(element);
        
        List<WebElement> options = sel.getOptions();
        for (int i = 0; i < options.size(); i++) {
        	
        	sel.selectByIndex(i);
        	WebElement option = sel.getFirstSelectedOption();
        	System.out.println(option.getText());
        	
			
		}
		

	}

}
