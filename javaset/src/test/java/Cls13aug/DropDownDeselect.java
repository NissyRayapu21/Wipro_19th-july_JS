package Cls13aug;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DropDownDeselect {

	public static void main(String[] args) throws InterruptedException {
        ChromeOptions chromeOptions = new ChromeOptions();
	    WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(chromeOptions);
        driver.get("https://grotechminds.com/multiple-select/?");
        
        //driver.manage().window().maximize();
        
        WebElement drp = driver.findElement(By.id("automobiles"));
        Select sel = new Select(drp);
        
        sel.selectByIndex(0);
        Thread.sleep(2000);
        sel.selectByIndex(1);
        Thread.sleep(2000);
        sel.selectByVisibleText("SUV");
        Thread.sleep(2000);
        sel.deselectByIndex(0);
        Thread.sleep(2000);
        sel.deselectAll();
        Thread.sleep(1000);
        driver.close();        
	}

}
