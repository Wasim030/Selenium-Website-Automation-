package webDriver_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath_text {

	@SuppressWarnings("unused")
	public static void main(String[] args) throws InterruptedException {
		
System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");

        
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/electronics/");
        Thread.sleep(3000);
        driver.findElement(By.xpath("//a[text()='Register']")).click();
        Thread.sleep(3000);
        WebElement heading = driver.findElement(By.xpath("//h1[text()='Register']"));
        if (heading.isDisplayed() && heading.getText().equals("Register")) {
			
        	System.out.println("pass>>>Register page is display succcessfully");
        }	else	{
        	System.out.println("fail>>>Register page is not display ");
        
		}
	}
}
