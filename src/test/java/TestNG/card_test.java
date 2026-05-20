package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import generic_class.Base_test;

public class card_test extends Base_test {
	
	@Test 
	public void add_to_card() throws InterruptedException {
		WebElement element = driver.findElement(By.id("small-searchterms"));
		element.clear();
		element.sendKeys("laptop");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
		driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
		Thread.sleep(2000);
		
		
	}
	
		@Test
		public void update_add_card() throws InterruptedException {
			
		driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
		WebElement element = driver.findElement(By.xpath("(//input[@type='text'])[2]"));
		element.clear();
		element.sendKeys("5");
		driver.findElement(By.xpath("//input[@name='updatecart']")).click();
		Thread.sleep(2000);
			
		}
		
		@Test
		public void purchare_add_to_card() {
			driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
			driver.findElement(By.id("termsofservice")).click();
			driver.findElement(By.id("checkout")).click();
			//driver.findElement(By.xpath("//input[@onclick='billing.save()']")).click();
			//driver.findElement(By.xpath("//input[@onclick='Shipping.save()']")).click();
			//driver.findElement(By.xpath("//input[@value='Ground__Shipping.FixedRate']")).click();
			//driver.findElement(By.xpath("//input[@value='Payment.CashnOnDelivery']")).click();
			//driver.findElement(By.xpath("PaymentMethod.save()")).click();
			//driver.findElement(By.xpath("(//div[@class='step-title'])[4]'")).click();
		    //driver.findElement(By.xpath("paymentInfo.save()")).click();
			//driver.findElement(By.xpath("setLocation('/')")).click();
			
		}
		@Test
		public void check_order_placement() throws InterruptedException {
			WebElement element2 = driver.findElement(By.xpath("//a[text()='Orders']"));
			Thread.sleep(2000);
			
			//typecasting
			JavascriptExecutor js=(JavascriptExecutor)driver;
			js.executeScript("arguments[0].scrollIntoView(true)",element2);
			Thread.sleep(2000);
			element2.click();
			
			
		}
		@Test
		public void remove_add_to_card() throws InterruptedException {
			driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
			driver.findElement(By.name("removefromcard")).click();
			driver.findElement(By.xpath("//input[@name='updatecart']")).click();
			Thread.sleep(2000);
		}
	}

