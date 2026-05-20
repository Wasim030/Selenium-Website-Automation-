package webDriver_methods;

import org.openqa.selenium.chrome.ChromeDriver;

public class get_title {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");

        //it will launch the browser and store the reference in a variable and ctrl+1 is used to given suggestion of the driver automatically  
        ChromeDriver driver = new ChromeDriver();
        
        //open the web application ,by passing fully qualified url
        driver.get("https://www.facebook.com/");
        
        String title=driver.getCurrentUrl();
        System.out.println(title);
        
        if (title.contains("facebook")) {
     	   
     	   System.out.println("Test case is pass...");
        }else {
     	   
     	   System.out.println("Test case is fail...");
        }
 		// TODO Auto-generated method stub
		// TODO Auto-generated method stub

	}

}
