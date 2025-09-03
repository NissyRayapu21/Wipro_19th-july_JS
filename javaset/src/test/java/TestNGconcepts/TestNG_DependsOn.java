package TestNGconcepts;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestNG_DependsOn {
	@Test

	public void login() throws InterruptedException {

	    ChromeOptions chromeOptions = new ChromeOptions();
		WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(chromeOptions);
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        
        //enter text in username field
        
        Thread.sleep(2000);
        WebElement username = driver.findElement(By.name("username"));
        username.sendKeys("Admin");
        
        //enter password field
        Thread.sleep(2000);
        WebElement password = driver.findElement(By.xpath("//input[@name='password']"));
        password.sendKeys("admin123");
        
        //enter login button
        Thread.sleep(2000);
        WebElement loginbutton  = driver.findElement(By.xpath("//button[@type = 'submit']"));
        loginbutton.click();
        
        Thread.sleep(2000);
	
      
	}      

 
	@Test(dependsOnMethods = {"login"},groups = {"Sanity" , "Regression"})

	public void testcheckbox() throws InterruptedException {
 
    	ChromeOptions chromeOptions = new ChromeOptions();
    	WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(chromeOptions);
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        
        WebElement option1 = driver.findElement(By.xpath("//input[@id='checkBoxOption1']"));
        option1.click();
        Thread.sleep(1000);

}
	}

