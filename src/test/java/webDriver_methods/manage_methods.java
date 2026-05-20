package webDriver_methods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;

public class manage_methods {

	public static void main(String[] args) throws Exception {
		
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");

        //it will launch the browser and store the reference in a variable and ctrl+1 is used to given suggestion of the driver automatically  
        ChromeDriver driver = new ChromeDriver();
        System.out.println(driver);
        Thread.sleep(2000);
        driver.manage().window().setSize(new Dimension(1300,500));
        Thread.sleep(2000);
        driver.manage().window().setPosition(new Dimension(800,600));
        
		// TODO Auto-generated method stub

	}

}
