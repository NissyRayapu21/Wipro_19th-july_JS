package Cls14aug;


		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;
		import org.openqa.selenium.support.ui.ExpectedConditions;
		import org.openqa.selenium.support.ui.WebDriverWait;

		import java.time.Duration;
public class WaitsEx {

		    public static void main(String[] args) {
		        WebDriver driver = new ChromeDriver();
		       

		        // Open URL
		        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		        // Wait for login page to load completely
		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		        // Validate page title
		        String act_title = driver.getTitle();
		        if (act_title.equals("OrangeHRM")) {
		            System.out.println("✅ Title is Matched");
		        } else {
		            System.out.println("❌ Title is Mismatched");
		            driver.quit();
		            return;
		        }

		        try {
		            // Wait for username and password fields to be visible
		            WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
		            WebElement password = driver.findElement(By.name("password"));
		            WebElement loginBtn = driver.findElement(By.cssSelector(".orangehrm-login-button"));

		            // Enter credentials
		            username.sendKeys("Admin");
		            password.sendKeys("admin123");
		            loginBtn.click();

		            // Wait for dashboard to load (look for the "Dashboard" heading)
		            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Dashboard']")));

		            System.out.println("✅ Login successful. URL: " + driver.getCurrentUrl());

		        } catch (Exception e) {
		            System.out.println("❌ Login failed. URL: " + driver.getCurrentUrl());
		            e.printStackTrace();
		        } finally {
		            // Optional: close browser
                   // driver.quit();
		        }
		    }
		
}

		
		
		
		
		/*		
		// fluent wait 

				 Wait<WebDriver> wait1 =

					        new FluentWait<>(driver)

					            .withTimeout(Duration.ofSeconds(2))

					            .pollingEvery(Duration.ofMillis(300))

					            .ignoring(ElementNotInteractableException.class);
		 
					    wait1.until(

					        d -> {

					        	password.sendKeys("Displayed");

					          return true;

					        });
		 
		WebElement username = driver.findElement(By.name("username"));

				// explicit wait - applicable for single web element - selenium 4

				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

				 wait.until(d -> username.isDisplayed());		
		 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		 */

	