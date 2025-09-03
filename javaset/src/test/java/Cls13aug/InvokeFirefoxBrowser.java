package Cls13aug;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class InvokeFirefoxBrowser {

	public static void main(String[] args) {
	
      FirefoxOptions firefoxOptions = new FirefoxOptions();
		
		//webdriver manager -download,setup,and maintenance
		
		WebDriverManager.firefoxdriver().setup();
        WebDriver driver = new FirefoxDriver(firefoxOptions);
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        

	}

}
