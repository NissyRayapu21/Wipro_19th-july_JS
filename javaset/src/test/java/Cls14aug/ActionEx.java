package Cls14aug;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ActionEx {
	
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions chromeOptions = new ChromeOptions();
	    WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(chromeOptions);
        driver.get("https://www.amazon.in/");
      
      
        //actions cls is used to simulate the mouse related activites
        
        Actions act = new Actions(driver);
        WebElement sell=driver.findElement(By.xpath("//a[normalize-space()='Sell']"));
        Thread.sleep(200);
        act.doubleClick(sell).perform();
        Thread.sleep(200);
        driver.navigate().back();
        Thread.sleep(200);
        
        //context
        WebElement mobiles= driver.findElement(By.xpath("//a[normalize-space()='Mobiles']"));
        act.contextClick(mobiles).perform();
        Thread.sleep(2000);
        
        driver.quit();
       

	}

}

