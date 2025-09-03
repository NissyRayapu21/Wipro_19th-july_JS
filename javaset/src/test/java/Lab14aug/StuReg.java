package Lab14aug;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StuReg {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions chromeOptions = new ChromeOptions();
	    WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(chromeOptions);
        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
        
        //driver.manage().window().maximize();
        //Name
        WebElement name = driver.findElement(By.xpath("//input[@id='name']"));
        name.sendKeys("OMG Jessy");
        Thread.sleep(2000);
        //email
        WebElement mail = driver.findElement(By.xpath("//input[@id='email']"));
        mail.sendKeys("jessy@gmail.com");
        Thread.sleep(2000);
        //gender
        WebElement radio = driver.findElement(By.xpath("(//input[@type='radio'])[2]"));
        radio.click();
        Thread.sleep(2000);
	    //moblie number
        WebElement no = driver.findElement(By.xpath("//input[@name='mobile']"));
        no.sendKeys("123456");
        Thread.sleep(2000);
        //date
        WebElement date = driver.findElement(By.name("dob"));
        date.sendKeys("21122002");
        Thread.sleep(2000);
        //subjects
        WebElement sub = driver.findElement(By.xpath("//input[@placeholder='Enter Subject']"));
        sub.sendKeys("Maths");
        Thread.sleep(2000);
        //hobbies
        WebElement hob = driver.findElement(By.xpath("//input[@id='hobbies']"));
        hob.click();
        Thread.sleep(2000);
        //picture
        WebElement pic = driver.findElement(By.xpath("//input[@id='picture']"));
        pic.sendKeys("C:/Users/jakar/OneDrive/Documents/santhosh.png");
        Thread.sleep(2000);
        //address
        WebElement add = driver.findElement(By.xpath("//textarea[@id='picture']"));
        add.sendKeys("Somewhere dont know");
        Thread.sleep(2000);
        //state
        WebElement st = driver.findElement(By.xpath("//select[@id='state']"));
        Select state = new Select(st);
        state.selectByVisibleText("NCR");
        
        //city
        WebElement cy= driver.findElement(By.xpath("//select[@id='city']"));
        Select city = new Select(cy);
        city.selectByVisibleText("Agra");
        Thread.sleep(2000);
        //login
        WebElement login = driver.findElement(By.xpath("//input[@type='submit']"));
        login.click();
        Thread.sleep(2000);

	}

}
