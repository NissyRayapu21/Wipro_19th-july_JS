package First;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Programs {
	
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
	public void Pro1() throws InterruptedException {
		driver.findElement(By.xpath("(//span[@class='menu-text'][normalize-space()='PROGRAMS'])[1]"));
		Thread.sleep(1000);
		
	}

}
