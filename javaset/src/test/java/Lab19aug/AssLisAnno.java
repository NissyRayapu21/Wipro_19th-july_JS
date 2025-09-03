package Lab19aug;


	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.Assert;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.Listeners;
	import org.testng.annotations.Test;
	import org.testng.asserts.SoftAssert;

import TestNGconcepts.TestNG_Listeners;
	@Listeners(TestNG_Listeners.class)
	public class AssLisAnno {
		WebDriver driver;
		@BeforeMethod
		public void Login() {
			driver = new ChromeDriver();
			driver.get("https://practicetestautomation.com/practice-test-login/");
		}
		@AfterMethod
		public void Close() {
			driver.close();
		}
		
		@Test(priority=1)
		public void Valid() {
			//hard
			driver.findElement(By.xpath("//input[@id='username']")).sendKeys("student");
			driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Password123");
			driver.findElement(By.xpath("//button[@id='submit']")).click();
			String Acturl=driver.getCurrentUrl();
			String Expurl = "https://practicetestautomation.com/logged-in-successfully/";
			//Assert.assertEquals(driver.getCurrentUrl(),Expectedurl,"Login Sucessfull");
			Assert.assertEquals(Acturl, Expurl,"Login Success");
		}
		@Test(priority=2)
		public void InValid() {
			//soft
			SoftAssert sa = new SoftAssert();
			driver.findElement(By.xpath("//input[@id='username']")).sendKeys("Jess");
			driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Password123");
			driver.findElement(By.xpath("//button[@id='submit']")).click();
			String Acturl=driver.getCurrentUrl();
			String Expectedurl = "https://practicetestautomation.com/logged-in-successfully/";
			//sa.assertEquals(driver.getCurrentUrl(),Expectedurl,"Login Failed");
			sa.assertEquals(Acturl,Expectedurl,"Login Failed");
			driver.quit();
			sa.assertAll();
		
		}
	}



