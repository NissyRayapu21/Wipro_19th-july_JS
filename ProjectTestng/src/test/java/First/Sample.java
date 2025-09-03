package First;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class Sample {
	
		WebDriver driver;
		@BeforeMethod
		public void Login() {
			driver = new ChromeDriver();
			driver.get("https://westfloridaahec.org/");
		}
		@AfterMethod
		public void Close() {
			driver.close();
		}
		
		@Test
		public void RegValid() throws InterruptedException {
			Thread.sleep(2000);
			//driver.findElement(By.xpath("//li[@class='fusion-mobile-nav-item fusion-mobile-current-nav-item menu-item-has-children']//span[@class='menu-text'][normalize-space()='My Account']")).click();
			//driver.findElement(By.xpath("//a[@class='fusion-bar-highlight']"));
			driver.findElement(By.xpath("//i[@class='fusion-dropdown-indicator']"));
			Thread.sleep(8000);
			driver.findElement(By.xpath("//input[@id='reg_username']")).sendKeys("Apple");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//input[@id='reg_email']")).sendKeys("apple@gmail.com");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//input[@id='reg_password']")).sendKeys("apple!@#$%12345");
			Thread.sleep(8000);
			driver.findElement(By.xpath("//button[normalize-space()='Register']")).click();
			Thread.sleep(1000);
	
	}

		@Test
		public void LogValid() throws InterruptedException {
			
			driver.findElement(By.xpath("//a[@class='fusion-bar-highlight']")).click();
			Thread.sleep(4000);
			driver.findElement(By.xpath("//input[@id='username']"));
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@id='password']"));
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[normalize-space()='Log in']"));
			Thread.sleep(1000);
			
			
		}
	
	
   


}
