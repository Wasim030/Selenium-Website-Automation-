package webDriver_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath_dynamic_amazon {

	public static void main(String[] args) throws InterruptedException {
		
System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");

        
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/?tag=msndeskabkin-21&ref=pd_sl_1tmvcmz30t_e&adgrpid=1329311168025487&hvadid=83082214468070&hvnetw=o&hvqmt=e&hvbmt=be&hvdev=c&hvlocint=&hvlocphy=143854&hvtargid=kwd-83082829756950:loc-90&hydadcr=5650_2377261&mcid=6233a7c588f136ff9af0c63d9f6745bc");
       
        driver.findElement(By.xpath("//button[@class='a-button-text']")).click();
        driver.findElement(By.name("field-keywords")).sendKeys("U TURN Mens's cotton casual printed striped latest T-shirt for men");
         
        //if we copy the path from the web element ,In the path we get single qoutes  (Mens's) we use double qoutes in the path ("U TURN Mens's cotton casual printed striped latest T-shirt for men")
        
        driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
        
       String name= driver.findElement(By.xpath("//span[text()=\"Men's Cotton Casual Printed Striped Stylish Latest T-Shirt for Men\"]")).getText();
       String prices= driver.findElement(By.xpath("//span[text()=\"Men's Cotton Casual Printed Striped Stylish Latest T-Shirt for Men\"]/ancestor::div[contains(@class,\"a-\")]")).getText();
       String price= driver.findElement(By.xpath("//span[text()=\"Men's Cotton Casual Printed Striped Stylish Latest T-Shirt for Men\"]/ancestor::div[contains(@class,\"a-\")]/descendant::span[@class='a-offscreen']")).getText();
       String percentage =driver.findElement(By.xpath("//span[text()=\"Men's Cotton Casual Printed Striped Stylish Latest T-Shirt for Men\"]/ancestor::div[contains(@class,\"a-\")]/descendant::span[@class='a-letter-space']")).getText();
        
        System.out.println(name+"\n"+prices+"\n"+price+"\n"+percentage);
        driver.close();
	}

}
//                    NoSuchElementException Error will occurred we should do for try and catch block Exception to avoid the such error ,
//                    In the try and catch block we should write the code for which exception will occured that could be wrote in to the try block 

//                                                   for example 
//----------------------------------------------------------------------------------------------------
//       try {
//	         driver.findElement(By.xpath("//button[@class='a-button-text']")).click();
//           }catch ( NoSuchElementException e ) {   
//            In that we have seen 2 methods (java exception and webdriver exception we have to use the webdriver exception )
//           }



