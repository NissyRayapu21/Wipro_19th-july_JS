package Cls14aug;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DateDay {

	public static void main(String[] args) throws InterruptedException {
		   ChromeOptions chromeOptions = new ChromeOptions();
		    WebDriverManager.chromedriver().setup();
	        WebDriver driver = new ChromeDriver(chromeOptions);
	        driver.get("https://ui.shadcn.com/docs/components/date-picker");
	        
	        //driver.manage().window().maximize();
	        
	        WebElement t = driver.findElement(By.xpath("//button[@id = 'date']"));
	        t.click();
	        Thread.sleep(2000);
	        
	    
	        WebElement date = driver.findElement(By.xpath("//button[@aria-label='Thursday, August 21st, 2025, selected']"));
	        date.click();
	        Thread.sleep(2000);
	        
	        WebElement date1 = driver.findElement(By.cssSelector("button[aria-label='Monday, August 4th, 2025, selected']"));
	        date1.click();
	        Thread.sleep(2000);
	        

	}

}
