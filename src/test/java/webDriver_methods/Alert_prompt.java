package webDriver_methods;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Alert_prompt {
    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup(); // auto-detects Chrome 144
        WebDriver driver = new ChromeDriver();

        driver.get("https://demowebshop.tricentis.com/electronics");
    }
}
