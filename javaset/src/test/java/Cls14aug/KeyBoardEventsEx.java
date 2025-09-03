package Cls14aug;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class KeyBoardEventsEx {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions chromeOptions = new ChromeOptions();
	    WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(chromeOptions);
        driver.get("https://www.facebook.com/");
        
        Actions act= new Actions (driver);
        
       WebElement mail=driver.findElement(By.xpath("//input[@id='email']"));
        act.moveToElement(mail).keyDown(Keys.SHIFT).sendKeys("jessy").keyUp(Keys.SHIFT).build().perform();
        
        Thread.sleep(2000);
        
        WebElement pwd = driver.findElement(By.xpath("//input[@type='password']"));
       // WebElement pwd1=driver.findElement(By.cssSelector("#pass"));
       // pwd.click();
        act.moveToElement(pwd).click().sendKeys("omg").release().build().perform();
          Thread.sleep(1000); 
          driver.quit();
        
      

	}

}
