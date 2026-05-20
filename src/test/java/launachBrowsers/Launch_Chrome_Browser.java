package launachBrowsers;

import org.openqa.selenium.chrome.ChromeDriver;

public class Launch_Chrome_Browser {

    public static void main(String[] args) {
        
    	//set the chrome driver launch
    	System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");

          //it will launch the browser and store the reference in a variable and ctrl+1 is used to given suggestion of the driver automatically  
          ChromeDriver driver = new ChromeDriver();
          
          //open the web application ,by passing fully qualified url
          driver.get("https://www.youtube.com/");
    }
}

//step for creating the object 
//  1.create the object 
//  2.launch browser
//  3.enter url 
//  4.open the application which we want 
