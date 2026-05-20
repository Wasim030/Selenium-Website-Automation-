package webDriver_methods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;


public class All_methods {


	@SuppressWarnings("unused")
	public static void main(String[] args) throws Exception {
		 System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
		  ChromeDriver driver = new ChromeDriver();
		  driver.get("https://www.instagram.com/");
		  driver.manage().window().maximize();
		  Thread.sleep(3000);
		  
		  //String title=driver.getTitle();
		  
		 // if (title.contains("")) {
	     	   
	     //	   System.out.println("Test case is pass...");
	       // }else {
	     	   
	     	 //  System.out.println("Test case is fail...");
	       // }
		 Dimension size = driver.manage().window().getSize();
		 System.out.println(size);
		 System.out.println(size.getHeight());
		 System.out.println(size.getWidth());
		 
		Point position= driver.manage().window().getPosition();
		System.out.println(position);
		 System.out.println(position.getX());
		 System.out.println(position.getY());
		 
		  Dimension dimension = new Dimension(1200, 800);
	       driver.manage().window().setSize(dimension);
		 
		 
		


			
			
		 
		 
		  
		  
		//  String source=driver.getPageSource();
		  
		 //System.out.println(source);
		  
		  
		  
		//  driver.navigate().back();
		  //Thread.sleep(3000);
		  //driver.navigate().forward();
		//  Thread.sleep(3000);
		 // driver.navigate().refresh();
		  //Thread.sleep(3000);
		  //driver.navigate().to("https://www.instagram.com/accounts/password/reset/");
		  
		  
		  
		  
	}

}
