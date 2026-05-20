package Alter_popup_class;

		import org.openqa.selenium.By;
		import org.openqa.selenium.chrome.ChromeDriver;

		public class Alter_popup_class {

			public static void main(String[] args) throws InterruptedException {
				
				System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
				 ChromeDriver driver = new ChromeDriver();
			        driver.manage().window().maximize();
			        driver.get("https://demowebshop.tricentis.com/electronics");
			        
			        driver.findElement(By.xpath("//input[@value='Search']")).click();
			        Thread.sleep(2000);
			        
			        //Handle the alter popup
			        driver.switchTo().alert().accept();
			        driver.findElement(By.linkText("Register")).click();
			        
			}
		}
		
		
		


    	/*                       Alert popup or javascript popup
		 * ----------------------------------------------------------------------------------
		 * it is called as javascript pop because it is design by using javascript programming language
		 * it is classified into three types
		 *   1.Alert
		 *   2.Confiramation
		 *   3.prompt
		 *  
		 *  Charactreistic
		 *  ---------------------
		 *  it is appear in the URl bar
		 *  we cant inspect the popup
		 *  we cant move this popup 
		 *  without handling the popup, we cant perform any futhor action
		 *  
		 *                      Note
		 * --------------------------------------------------------------------------------------------------------------------                     
		 *  without handling the javascript popup ,if we will try to perform any futhor action then it will throw Unhandled Exception
		 *  
		 *  how to handle javascript popup
		 *  ----------------------------------------------------------------------- 
		 *  To handle this javscript popup, we have to swicth to driver control interface
		 *  
		 *  
		 *                           Hierachy of Alert popup
		 *  -------------------------------------------------------------------------------------------
		 *  
		 *  SwitchTo()---->TargetLocator(interface)
		 *                   |
		 *                   |----------> Window(String win Id)
		 *                   |----------> Frame()
		 *                   |----------> alert()----> Alter(interface)
		 *                                               |
		 *                                               |----------> Accpet() ----------void()     
		 *                                               |----------> Dimiss() ----------void()
		 *                                               |----------> sendkeys("  ")-----void()
		 *                                               |----------> get Text()---------return type is string(class)
		 */                                            
	