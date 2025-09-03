package Cls16aug;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WindowHandlesEx {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions chromeOptions = new ChromeOptions();
	    WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(chromeOptions);
        driver.get("https://the-internet.herokuapp.com/windows");
        
        driver.manage().window().maximize();
        
        //click on link to open the child window
        WebElement clickhere=driver.findElement(By.xpath("//a[normalize-space()='Click Here']"));
        clickhere.click();
        Thread.sleep(2000);
        
        //fetch all the window handles = there will be two
        //click on link to open new window
        
        Object[] windowHandles = driver.getWindowHandles().toArray();
        System.out.println(windowHandles);
        driver.switchTo().window((String) windowHandles[1]);
        
        // assert to title of new window
        
        String title=driver.getTitle();
        System.out.println("page title is : " + title);
        Thread.sleep(2000);
        
        driver.close();
        driver.switchTo().window((String) windowHandles[0]);
        
        driver.quit();

	}

}
