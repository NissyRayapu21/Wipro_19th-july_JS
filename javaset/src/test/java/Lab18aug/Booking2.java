package Lab18aug;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


import io.github.bonigarcia.wdm.WebDriverManager;

public class Booking2 {

	public static void main(String[] args) throws InterruptedException {
		
	    ChromeOptions chromeOptions = new ChromeOptions();
		WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(chromeOptions);
        driver.get(" https://phptravels.net/");
        //maximize window
        driver.manage().window().maximize();
        
        //hotel
        WebElement hot = driver.findElement(By.xpath("//span[contains(text(),'Hotels')]"));
        hot.click();
       
       //citydropdown
        WebElement city = driver.findElement(By.cssSelector("#select2-hotels_city-container"));
       // Select sel=new Select(city);
        //sel.selectByVisibleText("Dubai");
        city.sendKeys("Dubai");
        city.sendKeys(Keys.ENTER);
  
        //checkin
        WebElement in = driver.findElement(By.xpath("//input[@id='checkin']"));
        in.click();
        WebElement dt=driver.findElement(By.xpath("//body[1]/div[5]/div[1]/table[1]/tbody[1]/tr[4]/td[5]"));
        dt.click();
       
        //checkout
       WebElement out = driver.findElement(By.xpath("//input[@id='checkout']"));
        out.click();
        WebElement dto =driver.findElement(By.xpath("//body[1]/div[6]/div[1]/table[1]/tbody[1]/tr[5]/td[7]"));
        dto.click();
        //guest
        WebElement tra = driver.findElement(By.xpath("//a[@data-toggle='dropdown']"));
        tra.click();
        //search
        WebElement search = driver.findElement(By.xpath("//button[@type='submit']"));
        search.click();
        
        
        
       
        
        

	}

}
