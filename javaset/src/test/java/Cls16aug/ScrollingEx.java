package Cls16aug;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ScrollingEx {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions chromeOptions = new ChromeOptions();
	    WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(chromeOptions);
        driver.get("https://www.amazon.in/");
        //maximize window
        driver.manage().window().maximize();
        
        WebElement aboutamz = driver.findElement(By.xpath("//a[normalize-space()='About Amazon']"));
        Actions act = new Actions(driver);
        
        Thread.sleep(2000);
        
        act.scrollToElement(aboutamz).perform();
        aboutamz.click();
        Thread.sleep(1000);
        driver.quit();
        
	}

}
