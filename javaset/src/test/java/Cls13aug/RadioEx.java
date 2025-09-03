package Cls13aug;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class RadioEx {

	public static void main(String[] args) throws InterruptedException {
		 ChromeOptions chromeOptions = new ChromeOptions();
			
			WebDriverManager.chromedriver().setup();
	        WebDriver driver = new ChromeDriver(chromeOptions);
	        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	        
	        WebElement Radio3 = driver.findElement(By.xpath("//input[@value='radio3']"));
	        Radio3.click();
	        Thread.sleep(2000);
	       
	        /*WebElement Radio1 = driver.findElement(By.xpath("//input[@value='radio1']"));
	        Radio1.click();
	        Thread.sleep(2000); //working but one after another//
	        */

	}

}
