package FindElements_multiple_webElement;



import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class find_multiple_webelement {

	public static void main(String[] args) {
		

		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");
       
        // find number of links present 
	    List<WebElement> allLinks = driver.findElements(By.tagName("a")); //crtl + 1 show the sugesstion of the webElements
	    System.out.println("Total number of links: " + allLinks.size()); // size is show the on of links 
	    System.out.println();
	    
	   // List<WebElement> allLinks2=	driver.findElements(By.cssSelector("a"));
	   // System.out.println(allLinks2.size());
	   // System.out.println();
	    
	    //List<WebElement> allLinks3 =  driver.findElements(By.xpath("//a"));
	    //System.out.println(allLinks3.size());
	    //driver.quit();
	    
	    for (int i = 0; i < allLinks.size(); i++) { //( we have to use different type of loop concept to find the all the element of wep page , for loops ,for each loops ,while loop , do while loop there are 4 type )
			WebElement link = allLinks.get(i);
			String text = link.getText();
			if (!text.isEmpty()) {
				System.out.println((i + 1) + ". " + text);
			}
		}

		driver.quit();
	}
}


	



//how you find ,how many links and type ? interview question 
//To find how many links are present on a web page, we use Selenium’s findElements() method with the <a> tag, because all hyperlinks are defined using the <a> tag in HTML.
//----------------------Example-------------------------
//List<WebElement> allLinks = driver.findElements(By.tagName("a"));
//System.out.println("Total links: " + allLinks.size());
//-----------------------------------------------------
//why return list<string> in FindElements but why not set<string> ?

//Order matters – Elements are returned in the order they appear on the page. Lists maintain insertion order; Sets do not.
//Duplicates are allowed – A page might have multiple identical-looking links (same text/href), but we may still need to interact with each of them.
//WebElement type – The return is a list of elements (WebElement), not just strings. We can fetch their properties later (like getText(), getAttribute()).
//----------------------------------------------------------------------------------------------------------------------

// list<string>
//-------------
// it is one of the interface persent in java 
// it is used to stored the multiple object 
// it allow the duplicated values so that we use for list<string> in FindElements
//      (operation in list )
//       *add
//       *update
//       *search
//       *contains
//       *size()
//       *get(int)->object creating in int type

// set<string>
//------------
//it is one of the interfae presenet in java 
//it is used to stored the multiple object but it not allow the duplicated values


// public list <WebElement>FindElements(By class)
// ---------------------------------------------
// it is one of the method present in search contents interface 
// it is used find the multiple WebElement of similar type 
// similar type of WebElement means there tag name should same
// it is a parameterize method which will accpect (BY class)
// the locator which will pass find element methods should show (1 of n matching )
// it return type is list<webElement>
// it will return list collection because ,it allows the duplicated 

// FindElement(By class)
//------------------------
// id and name locator 
// it only showing (1 of 1 matching )

// FindElements(By class)
//-------------------------
// classname, tagname, css selector and xpath locator are using in findelements methods
// it showing (1 of n or many matching )


//list<WebElement>allLinks
//|
//|--->Size()---> no of links
//---->get(int)-->WebElement(interface)----links---->
//                                                   |---> getText()--->String-->text
//                                                                        |
//                                                                        |--->isEmpty()---[boolean]
//                                                                        |--->isBlank()---[boolean]


