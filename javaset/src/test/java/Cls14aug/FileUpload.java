package Cls14aug;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FileUpload {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions chromeOptions = new ChromeOptions();
	    WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(chromeOptions);
        driver.get("https://the-internet.herokuapp.com/upload");
        
        //driver.manage().window().maximize();
        
        WebElement fileup = driver.findElement(By.xpath("//input[@id='file-upload']"));
        fileup.sendKeys("C:\\Users\\jakar\\Downloads\\isPrime.java");
        Thread.sleep(2000);
        
        //submit
        WebElement sub = driver.findElement(By.xpath("//input[@value='Upload']"));
        sub.click();
        
        //validate
        WebElement vmsg = driver.findElement(By.xpath("//h3[normalize-space()='File Uploaded!']"));
        
        if(vmsg.isDisplayed()) {
        	System.out.println("Yes Displayed");	
        }else {
        	System.out.println("Not displayed");
        }
        
        driver.quit();
        
	    

	}

}
