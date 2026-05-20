package webDriver_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class demo_xpath_attribute_contains {

    public static void main(String[] args) throws InterruptedException {

        // Set path to ChromeDriver
        System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");

        // Launch browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open Instagram login page
        driver.get("https://www.instagram.com/");
        Thread.sleep(3000);

        // Enter username and password
        driver.findElement(By.xpath("//input[contains(@aria-label,'Phone number, username, or email')]")).sendKeys("wasim@gmail.com");
        driver.findElement(By.xpath("//input[contains(@aria-label,'Password')]")).sendKeys("wasim123");

        // Click login button
        WebElement loginButton = driver.findElement(By.xpath("//div[contains(text(),'Log in')]"));
        loginButton.click();

        // Wait for login response
        Thread.sleep(5000);

        try {
            // Check if error message appears
            WebElement error = driver.findElement(By.xpath("//*[contains(text(),'Sorry, your password was incorrect')]"));
            if (error.isDisplayed()) {
                System.out.println("Login unsuccessful: Incorrect credentials.");
            }
        } catch (Exception e) {
            // If no error, assume login is successful (basic check)
            System.out.println("Login successful.");
        }

        // Close browser
        driver.quit();
    }
}

