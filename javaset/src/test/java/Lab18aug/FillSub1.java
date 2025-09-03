package Lab18aug;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import TestNGconcepts.TestNG_Listeners;
import io.github.bonigarcia.wdm.WebDriverManager;


@Listeners(TestNG_Listeners.class)
public class FillSub1 {
//public static void main(String[] args) throws InterruptedException {
		@Test
		public void fillform() throws InterruptedException {
			
			
	    ChromeOptions chromeOptions = new ChromeOptions();
		WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(chromeOptions);
        driver.get("https://www.techlistic.com/p/selenium-practice-form.html");
        //maximize window
        driver.manage().window().maximize();
        
        //firstname
        WebElement fn=driver.findElement(By.xpath("//input[@name='firstname']"));
        fn.sendKeys("OMG");
        Thread.sleep(1000);
        WebElement ln=driver.findElement(By.xpath("//input[@name='lastname']"));
        ln.sendKeys("Jessy");
        Thread.sleep(1000);
        //gender
        WebElement gender=driver.findElement(By.xpath("//input[@id='sex-1']"));
        gender.click();
        Thread.sleep(1000);
        //years of exp
        WebElement exp = driver.findElement(By.xpath("//input[@id='exp-0']"));
        exp.click();
        Thread.sleep(1000);
        //date
        WebElement dt = driver.findElement(By.xpath("//input[@id='datepicker']"));
        dt.sendKeys("18-8-25");
        Thread.sleep(1000);
        //pro
        WebElement pro = driver.findElement(By.xpath("//input[@id='profession-1']"));
        pro.click();
        Thread.sleep(1000);
        //tool
        WebElement tool = driver.findElement(By.xpath("//input[@id='tool-2']"));
        tool.click();
        Thread.sleep(1000);    
        //con
        WebElement conti = driver.findElement(By.xpath("//select[@id='continents']"));
        Select sel = new Select(conti);
        sel.selectByVisibleText("South America");
        Thread.sleep(1000);
        //commands
        WebElement com = driver.findElement(By.xpath("//option[normalize-space()='Browser Commands']"));
        com.click();
        Thread.sleep(1000);
        //upload picture
        WebElement pic = driver.findElement(By.xpath("//input[@id='photo']"));
        pic.sendKeys("C:/Users/jakar/OneDrive/Documents/santhosh.png");
        Thread.sleep(1000);
        //submit
        WebElement sub = driver.findElement(By.xpath("//button[@id='submit']"));
        sub.click();
        Thread.sleep(2000);
        driver.close();
        
        }
}
		
		

