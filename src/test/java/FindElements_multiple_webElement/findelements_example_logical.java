package FindElements_multiple_webElement;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class findelements_example_logical {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        driver.get("https://demowebshop.tricentis.com/electronics");
        
        driver.findElement(By.linkText("Register")).click();
        
        // Get all text and password input fields
        List<WebElement> textfields = driver.findElements(By.xpath("//input[@type='text' or @type='password']"));
        System.out.println("Total number of text/password fields: " + textfields.size());
        System.out.println();

        // Fill and print values
        for (WebElement textfield : textfields) {
            String fieldName = textfield.getAttribute("name");
            String valueToEnter = "";

            if (fieldName != null) {
                switch (fieldName) {
                    case "FirstName":
                        valueToEnter = "Wasim";
                        break;
                    case "LastName":
                        valueToEnter = "Akram";
                        break;
                    case "Email":
                        valueToEnter = "wasim.akram123@example.com";
                        break;
                    case "Password":
                        valueToEnter = "Test@123";
                        break;
                    case "ConfirmPassword":
                        valueToEnter = "Test@123";
                        break;
                    default:
                        valueToEnter = "Default";
                        break;
                }
                textfield.sendKeys(valueToEnter);
                System.out.println("Entered in field [" + fieldName + "]: " + valueToEnter);
            } else {
                textfield.sendKeys("Unknown");
                System.out.println("Entered in unknown field: Unknown");
            }

            Thread.sleep(1000);
        }

        System.out.println();
        
        // Get all radio buttons
        List<WebElement> radios = driver.findElements(By.xpath("//input[@type='radio']"));
        System.out.println("Total number of radio buttons: " + radios.size());
        System.out.println();

        int radioIndex = 1;
        for (WebElement radio : radios) {
            String value = radio.getAttribute("value");
            radio.click();
            System.out.println("Clicked radio button " + radioIndex + " with value: " + value);
            radioIndex++;
            Thread.sleep(1000);
        }

        driver.close();
	}
}
