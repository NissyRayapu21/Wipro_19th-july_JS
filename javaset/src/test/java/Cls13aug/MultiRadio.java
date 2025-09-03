package Cls13aug;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MultiRadio {

	public static void main(String[] args) throws InterruptedException {
		 ChromeOptions chromeOptions = new ChromeOptions();
			
			WebDriverManager.chromedriver().setup();
	        WebDriver driver = new ChromeDriver(chromeOptions);
	        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	        
		   //maximize the window
		   driver.manage().window().maximize();
		
	       List<WebElement> radio = driver.findElements(By.xpath("//input[@type='radio']"));
	       
	       int size = radio.size();
	       System.out.println(size);
	       
	       //for loop to iterate in the list of checkboxes
	       
	       for ( int i =0; i<size; i++) {
	    	   Thread.sleep(1000);
	    	   radio.get(i).click();
	       }
			 

	}

}


