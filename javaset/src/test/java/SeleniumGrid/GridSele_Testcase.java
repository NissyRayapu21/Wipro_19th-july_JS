package SeleniumGrid;


	 
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebElement;
	import org.testng.annotations.Test;
	 
	
	 
	public class GridSele_Testcase extends Grid_Helper {	
		@Test
		public void login() throws InterruptedException {

			WebElement Username = getDriver().findElement(By.xpath("//input[@placeholder='Username']"));
			Username.sendKeys("Admin");
			Thread.sleep(1000);
			// name locator 
			WebElement Password  = getDriver().findElement(By.xpath("//input[@name='password']"));
			Password.sendKeys("admin123");
			Thread.sleep(1000);
			WebElement LoginButton = getDriver().findElement(By.xpath("//button[@type = 'submit']"));
			LoginButton.click();
			Thread.sleep(2000);
		}
	 
	}


