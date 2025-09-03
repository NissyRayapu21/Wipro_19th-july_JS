package SeleniumGrid;


	import java.net.MalformedURLException;
	import java.net.URL;
	 
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;
	public class Grid_Helper {
	 
		// remote web driver to support remote computers and browsers
		// Thread local is for the parallel execution support
	 
		protected static ThreadLocal<RemoteWebDriver> driver = new ThreadLocal<RemoteWebDriver>();
	 
		public static String remote_url = "http://10.115.155.216:4444/";
	 
		@BeforeMethod
		public void setDriver() throws MalformedURLException {
	 
			ChromeOptions options = new ChromeOptions();
			driver.set(new RemoteWebDriver(new URL(remote_url), options));
			driver.get().get("https://opensource-demo.orangehrmlive.com/");
			driver.get().manage().window().maximize();
			
/*			//Set path to EdgeDriver executable
	        System.setProperty("webdriver.edge.driver", "C://Users//jakar//Downloads//edgedriver_win64//msedgedriver.exe/");
	        // Create EdgeDriver instance
	        WebDriver driver = new EdgeDriver();
	         //open web page
			 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		*/
			    FirefoxOptions options1 = new FirefoxOptions();
				driver.set(new RemoteWebDriver(new URL(remote_url), options1));
				driver.get().get("https://opensource-demo.orangehrmlive.com/");
				driver.get().manage().window().maximize();	
		        
	 
		}
	
	 
		public WebDriver getDriver() {
			return driver.get();
		}
	 
		@AfterMethod
		public void closeBrowser() {
			//driver.get().quit();
			//driver.remove();
		}
	 
	}


