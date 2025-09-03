package Cls14aug;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FileDownload {

	public static void main(String[] args) {
		ChromeOptions chromeOptions = new ChromeOptions();
	    WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(chromeOptions);
        driver.get("https://the-internet.herokuapp.com/download");
        
        //driver.manage().window().maximize();
	    
        
        WebElement fd = driver.findElement(By.xpath("//a[@href='download/test-upload.txt']"));
        fd.click();
      //download the text file
        File f = new File("C:/Users/jakar/Downloads/test-upload.txt");
        
        //check whether the file exist or not
        
       if(f.exists()) {
    	   System.out.println("File present");
    	    }
       else {
    	   System.out.println("File Not present");
       }   
        
	
	
	}

}
