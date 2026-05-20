package iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class practice_iframe {

    public static void main(String[] args) throws InterruptedException {
        
        System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
        
       
        WebElement textfield = driver.findElement(By.id("name"));
        textfield.sendKeys("wasim");

        WebElement frame1 = driver.findElement(By.xpath("//iframe[@id='frm1']"));
        driver.switchTo().frame(frame1);
        WebElement dropdown = driver.findElement(By.xpath("(//select[@id='selectnav1'])[1]"));
        Select sel = new Select(dropdown);
        sel.selectByIndex(2);
        Thread.sleep(2000); 
        driver.switchTo().defaultContent();
        Thread.sleep(2000);
        textfield.clear();
        
        
        WebElement frame2 = driver.findElement(By.xpath("//iframe[@id='frm2']"));
        driver.switchTo().frame(frame2);
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@class='bcTextBox']")).sendKeys("Akram",Keys.TAB,"dhoni");
        driver.findElement(By.id("malerb")).click();
        driver.findElement(By.id("englishchbx")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("hindichbx")).click();
        driver.findElement(By.id("email")).sendKeys("wasim123@gmail.com");
        driver.findElement(By.id("password")).sendKeys("123456");
        driver.findElement(By.id("registerbtn")).click();
        driver.switchTo().defaultContent();
        textfield.sendKeys("virat");
        textfield.clear();
        
        
        WebElement frame3 = driver.findElement(By.xpath("//iframe[@id='frm3']"));
        driver.switchTo().frame(frame3);
        Thread.sleep(2000);
        WebElement textfield2 = driver.findElement(By.xpath("//input[@class='frmTextBox']"));
        textfield2.sendKeys("iyer");
        //WebElement dropdown2 = driver.findElement(By.xpath("//select[@id='selectnav1']"));
        //Select sel2 = new Select(dropdown2);
        //sel2.selectByIndex(2);
        //Thread.sleep(2000);
        
        WebElement frame4 = driver.findElement(By.id("frm1"));
        driver.switchTo().frame(frame4);
        Thread.sleep(2000);
        WebElement dropdown3 = driver.findElement(By.id("selectnav1"));
        Select sel3 = new Select(dropdown3);
        sel3.selectByIndex(2);
        Thread.sleep(2000);
        driver.switchTo().parentFrame();
        textfield2.clear();
        driver.switchTo().defaultContent();
        textfield.sendKeys("vikram");
        textfield.clear();
        Thread.sleep(3000);
        driver.quit();
    }
}
