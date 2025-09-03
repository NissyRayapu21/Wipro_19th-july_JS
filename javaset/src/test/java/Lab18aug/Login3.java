package Lab18aug;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import TestNGconcepts.TestNG_Listeners;
import io.github.bonigarcia.wdm.WebDriverManager;

//priority,parameter,skip,dependsOnMethod,listeners,Hard Assert


@Listeners(TestNG_Listeners.class)
public class Login3 {
	@Parameters({"username","password"})
	@Test(priority=0)//enabled=false(skip)
	public void valid (String username,String password) throws InterruptedException {
		if ( (username.equals("student")) && (password.equals("Password123"))) {
			
	        ChromeOptions chromeOptions = new ChromeOptions();
	        WebDriverManager.chromedriver().setup();
	        WebDriver driver = new ChromeDriver(chromeOptions);
	        
	        driver.get("https://practicetestautomation.com/practice-test-login/");
	        driver.manage().window().maximize();
	        
	        Thread.sleep(2000);
	        
	        // Enter username
	        WebElement username1 = driver.findElement(By.xpath("//input[@id='username']"));
	        username1.sendKeys("student");
	        Thread.sleep(1000);
	        
	        // Enter password
	        WebElement password1= driver.findElement(By.xpath("//input[@id='password']"));
	        password1.sendKeys("Password123");
	        Thread.sleep(1000);
	        
	        // Click Submit
	        WebElement sub = driver.findElement(By.id("submit"));
	        sub.click();
	        Thread.sleep(2000);
			
	        //verify
	        WebElement msg=driver.findElement(By.xpath("//h1[normalize-space()='Logged In Successfully']"));
	        if(msg.isDisplayed()) {
	        	System.out.println("Logged In Successfully");
	        }else {
	        	System.out.println("msg not found");
	        	
	        }
			
		}
	
		else {
			System.out.println("parameters not matched");
		
	        } 

	}
	
	   @Test(priority=1,dependsOnMethods= {"valid"})
	   public void invalid() throws InterruptedException {
		   ChromeOptions chromeOptions = new ChromeOptions();
	        WebDriverManager.chromedriver().setup();
	        WebDriver driver = new ChromeDriver(chromeOptions);
	        
	        driver.get("https://practicetestautomation.com/practice-test-login/");
	        driver.manage().window().maximize();
	        
	        //hard assert
	        String A= driver.getTitle();
	        System.out.println("page title is : "+ A);
	        String E="Test Login | Practice Test Automation";
	        Assert.assertEquals(A, E);
	        
	   
	       //invalid
	        WebElement un = driver.findElement(By.xpath("//input[@id='username']"));
	        un.sendKeys("Stu");
	        Thread.sleep(1000);
	        
	        // Enter password
	        WebElement pwd1= driver.findElement(By.xpath("//input[@id='password']"));
	        pwd1.sendKeys("Password123");
	        Thread.sleep(1000);
	        
	        // Click Submit
	        WebElement sub1 = driver.findElement(By.id("submit"));
	        sub1.click();
	        Thread.sleep(2000);
	       
	        //verify
	        WebElement msg1=driver.findElement(By.xpath("//div[@id='error']"));
	        if(msg1.isDisplayed()) {
	        	System.out.println("Invalid Credentials");
	        }else {
	        	System.out.println("msg not found");
	        	
	        }
	        
	        driver.quit();

	}
	   
	}

// <parameter name="username" value="student"/>
//  <parameter name="password" value="Password123"/>



/*  //logout
	        WebElement logout  = driver.findElement(By.xpath("//a[normalize-space()='Log out']"));
	        logout.click();
	        Thread.sleep(2000);
	       */

