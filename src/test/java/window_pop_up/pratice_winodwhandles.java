package window_pop_up;

import java.io.File;
import java.io.IOException;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class pratice_winodwhandles {
	
	public static void main(String[] args) throws InterruptedException, IOException {
		
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		
		// Search for mobile
		driver.findElement(By.name("q")).sendKeys("mobile", Keys.ENTER);
	
		
		// Click on first 6 mobiles
		for (int i = 1; i <= 6; i++) {
			driver.findElement(By.xpath("(//div[@class='_75nlfW'])[" + i + "]")).click();
			Thread.sleep(1000);
		}
		
		// Parent window handle
		String parentwindowID = driver.getWindowHandle();
		Set<String> allwindowIDs = driver.getWindowHandles();
		
		// Iterate over all windows
		for (String window : allwindowIDs) {
			driver.switchTo().window(window);
			
			
			String title = driver.getTitle();
			// Check for ai pluse mobile
			if (title.toLowerCase().contains("ai pluse")) {
				// Take screenshot of ai pluse mobile
				File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
				FileHandler.copy(src, new File("./src/test/resources/screenshots/facebook.png"));
				System.out.println("Screenshot taken for AI Pluse mobile: " + title);
				
				// Close ai pluse window
				driver.close();
			}
		}
		
		// Switch back to parent window
		driver.switchTo().window(parentwindowID);
	
		
		// Take screenshot of parent window
		File srcParent = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(srcParent, new File("./src/test/resources/screenshots/facebook.png"));
		System.out.println("Screenshot taken for Parent window");
		
		// Close parent window
		driver.close();
	}
}
