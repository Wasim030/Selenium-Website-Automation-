package Alter_popup_class;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_prompt {
	
	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
		 ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://testpages.herokuapp.com/styled/alerts/alert-test.html");
	        
	        driver.findElement(By.xpath("//input[@value='Show prompt box']")).click();
	        Thread.sleep(2000);
	        
	        Alert alert = driver.switchTo().alert();
	        System.out.println(alert.getText());
	        //alert.dismiss();

	        alert.sendKeys("hi");
	        alert.accept();
	        driver.close();
	}

}