package Cls19_20aug;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.io.File;
import java.io.FileInputStream;

import java.io.FileOutputStream;
import java.io.IOException;
 
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
 
public class ExcelWrite {
	//WebDriver driver;
	XSSFWorkbook workbook;
	XSSFSheet sheet;
	XSSFCell cell;

	@Test
	public void login() throws IOException {
		File src = new File ("C:\\Users\\jakar\\eclipse-workspace\\javaset\\TestData\\Data1.xlsx");
		FileInputStream fis = new FileInputStream(src);
		
		
	  	// load the work book
		workbook = new XSSFWorkbook(fis) ;
		sheet = workbook.getSheetAt(0);
		// create a for loop to iterate in the sheet of rows and columns
		for (int i = 1; i<= sheet.getLastRowNum(); i++) {
		 
            WebDriver driver;
            driver= new ChromeDriver();
         
			// launch the url
 
			driver.get("https://www.facebook.com/login");
			driver.manage().window().maximize();
			//get the title of page and write to excel
			String title=driver.getTitle();
			System.out.println(title);
			//write to excel sheet
			FileOutputStream fos=new FileOutputStream(src);
			//create cell and add data
			sheet.getRow(i).createCell(2).setCellValue(title);
			//peform operation and close connection
			workbook.write(fos);
			fos.close();
			
		}

}
}
