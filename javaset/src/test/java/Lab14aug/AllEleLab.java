package Lab14aug;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AllEleLab {

	public static void main(String[] args) throws InterruptedException {
		    ChromeOptions chromeOptions = new ChromeOptions();
		    WebDriverManager.chromedriver().setup();
	        WebDriver driver = new ChromeDriver(chromeOptions);
	        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	        
	        //radio
	        WebElement Radio3 = driver.findElement(By.xpath("//input[@value='radio3']"));
	        Radio3.click();
	        Thread.sleep(2000);
	        
	        //country
	        WebElement con = driver.findElement(By.xpath("//input[@placeholder='Type to Select Countries']"));
	        con.sendKeys("India");
	        Thread.sleep(1000);
	        
	        //dropdown option
	        WebElement drp= driver.findElement(By.xpath("//select[@id = 'dropdown-class-example']"));
	        Select sel = new Select(drp);
	        sel.selectByIndex(2);
	        Thread.sleep(1000);
	        
	        //checkbox
	        WebElement opt2 = driver.findElement(By.xpath("//input[@id='checkBoxOption2']"));
	        opt2.click();
	        Thread.sleep(1000);
	        
	        //swtich window
	        WebElement open = driver.findElement(By.xpath("//button[@id='openwindow']"));
	        open.click();
	        Thread.sleep(1000);
	        
	       //driver.navigate().back();
	        
	        Thread.sleep(100);
	        
	        //switch tab
	        //WebElement tab = driver.findElement(By.xpath("//a[@id='opentab']"));
	        WebElement tab = driver.findElement(By.cssSelector("#opentab"));
	        tab.click();
	        Thread.sleep(1000);
	       // driver.navigate().back();
	        Thread.sleep(100);
	        
	        //switch to alert
	         WebElement alt = driver.findElement(By.xpath("//input[@placeholder='Enter Your Name']"));
	         alt.sendKeys("Shiney");
	         Alert alt1 = driver.switchTo().alert();
	         alt1.accept();
	        
	          Thread.sleep(2000);
	        
	        
	        
	
	}

}
