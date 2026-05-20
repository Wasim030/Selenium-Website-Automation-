package webDriver_methods;

import org.openqa.selenium.chrome.ChromeDriver;

public class getpage_source {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");

        //it will launch the browser and store the reference in a variable and ctrl+1 is used to given suggestion of the driver automatically  
        ChromeDriver driver = new ChromeDriver();
        
        //open the web application ,by passing fully qualified url
        driver.get("https://www.facebook.com/");
        
        String source=driver.getPageSource();
        System.out.println(source);
	}
}