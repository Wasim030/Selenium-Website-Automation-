package webDriver_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath_dynamic {

	public static void main(String[] args) throws InterruptedException {
		

		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");

        
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");
        driver.findElement(By.name("q")).sendKeys("s25 ultra mobile");
        driver.findElement(By.xpath("//button[contains(@class,'iLD__')]")).click();
        
        String name= driver.findElement(By.xpath("//div[text()='Samsung Galaxy S25 Ultra 5G (Titanium Black, 256 GB)']")).getText();
        String price= driver.findElement(By.xpath("//div[text()='Samsung Galaxy S25 Ultra 5G (Titanium Black, 256 GB)']/ancestor::div[@class='cPHDOP col-12-12']/descendant::div[contains(@class,'DiR')]")).getText();
        
       System.out.println(name+"\n"+price);
       driver.quit();
	}
}

//ancestor::div[@class='_39kFie N3De93 JxFEK3 _48O0EI']
//descendant::div[contains(@class,'Nx9bqj CxhGGd')]
//span[text()='Samsung Galaxy S25 Ultra 5G (Titanium Silverblue, 1024 GB)']

// we don't use the (xpath contain) because of changing the dynamic html page and index will be changes (for example id='ygdy-udg_jnd') its not constant it will change constantly AND when refresh the page it will changing the address of the id and location
//we don't use (/../.. ) because of there are so many div tags between parents to child so that we go for ancestor(parent div tag  and descendant(child div tag )
