package Back_Class_TestNG;

import java.io.FileInputStream;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class data_provider {
	
	@DataProvider
	
	public void searchDataprovider() throws Exception{
		
		FileInputStream fis = new FileInputStream("./src/test/resources/testScriptData.xlsx");
		Workbook book = workbookFactory.create(fis);
		Sheet sheet = book.getSheet("SearchData");
		int rowNUm =sheet.getphysicalNumberofRows();
		
		String[][] data = new String[100][1];
		
	}
	@Test
	public void searchTest() {
		WebDriver driver = new ChromeDriver();
		driver.manage();
	}

}
