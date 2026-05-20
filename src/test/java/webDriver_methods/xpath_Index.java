package webDriver_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath_Index {

	public static void main(String[] args) throws InterruptedException {
		

		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");

        
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/electronics/");
        Thread.sleep(3000);
        driver.findElement(By.xpath("//a[text()='Register']")).click();
        driver.findElement(By.xpath("(//input[@name='Gender'])[1]")).click();
        driver.findElement(By.xpath("(//input[@type=\"text\"])[3]")).sendKeys("wasim");
        driver.findElement(By.xpath("(//input[@type=\"text\"])[4]")).sendKeys("Akram");
        driver.findElement(By.xpath("(//input[@type=\"text\"])[5]")).sendKeys("wasim@gmail.com");
        driver.findElement(By.xpath("(//input[@type='password'])[1]")).sendKeys("wasim123");
        driver.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys("wasim123");
        driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();

	}

}
                                                                                                                               
//syntax
//(tagName[@attributeName='attributeValue'])[index] 1 of 1

//find element only use for only one web element
//whenever xpath showing 1 or 10 or many we have to cover the xpath open and close bracket ,we have provide the index 
//At same syntax for xpath_text //(tagName[@attributeName='attributeValue'][index] 1 of 1)
//whenever xpath showing 1 or 10 or many that time only we go for xpath index 

//                         Note 

//whenever any xpath will show one of many(1 of 10) we should use index to find unqiue web element 
//In xpath index will start from 1

