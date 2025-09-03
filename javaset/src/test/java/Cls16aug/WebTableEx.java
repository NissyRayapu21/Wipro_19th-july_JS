package Cls16aug;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebTableEx {

	public static void main(String[] args) {
		ChromeOptions chromeOptions = new ChromeOptions();
	    WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(chromeOptions);
        driver.get("https://the-internet.herokuapp.com/tables\r\n");
        //maximize window
        driver.manage().window().maximize();
        
        //find the no.of rows present
        
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='table1']/tbody/tr"));
        
        int rcount = rows.size();
        System.out.println("No.of rows: "+rcount);
        //find the no.of columns  present
        
        List<WebElement> columns = driver.findElements(By.xpath("//table[@id='table1']/thead/tr[1]/th"));
        
        int colcount = columns.size();
        System.out.println("No.of rows: "+colcount);
        
        //text of cell
        
        WebElement celltext = driver.findElement(By.xpath("//table[@id = 'table1']/tbody/tr[4]/td[3]"));
        
        String actualcelltext = celltext.getText();
        String expectedcelltext = "tconway@earthlink.net";
        
        if(actualcelltext.equalsIgnoreCase(expectedcelltext)) {
        	System.out.println("The text matches");
        }else {
        	System.out.println("The text do not match");
        }
        driver.quit();
  
	}

}
