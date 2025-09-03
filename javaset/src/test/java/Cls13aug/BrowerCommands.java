package Cls13aug;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BrowerCommands {

	public static void main(String[] args) throws InterruptedException {
	    ChromeOptions chromeOptions = new ChromeOptions();
				WebDriverManager.chromedriver().setup();
		        WebDriver driver = new ChromeDriver(chromeOptions);
		        driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
		       
		        //maximize the window
		        driver.manage().window().maximize();
		        Thread.sleep(2000);
		        
		        //it get the page title
		        String title = driver.getTitle();
		        System.out.println(title);
		        
		        //fetch the current url
		        String url = driver.getCurrentUrl();
		        System.out.println(url);
		        
		        //get the source code of the html page
		        String pagesource = driver.getPageSource();
		        System.out.println(pagesource);
		     
		        //for closing current url page
		        driver.close();
		        
		        //for closing all page in browser
		        //driver.quit();
		        

	}

}
