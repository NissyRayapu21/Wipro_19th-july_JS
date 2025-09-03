package Cls14aug;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FrameEx {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions chromeOptions = new ChromeOptions();
	    WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(chromeOptions);
        driver.get("https://jqueryui.com/droppable/");
        
        //identify the iframe and switch to it
        //index or xpath can be used here
        
        Actions act = new Actions(driver);
        WebElement frm=driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
        driver.switchTo().frame(frm);
       //driver.switchTo().frame(0);
        Thread.sleep(2000);
        
        WebElement drag=driver.findElement(By.id("draggable"));
        WebElement drop=driver.findElement(By.id("droppable"));
        Thread.sleep(2000);
        act.dragAndDrop(drag, drop).perform();
        Thread.sleep(2000);
        driver.quit();
        

	}

}
