package Alter_popup_class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Alterpop_class {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://demo.automationtesting.in/Alerts.html");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // STEP 1: Click "Alert with Textbox" tab
        wait.until(ExpectedConditions
                .elementToBeClickable(By.xpath("//a[text()='Alert with Textbox ']")))
                .click();

        // STEP 2: Click prompt box button (NOW it becomes visible)
        wait.until(ExpectedConditions
                .elementToBeClickable(By.xpath("//button[@onclick='promptbox()']")))
                .click();

        // STEP 3: Handle prompt alert
        driver.switchTo().alert().sendKeys("Wasim");
        driver.switchTo().alert().accept();
    }
}
