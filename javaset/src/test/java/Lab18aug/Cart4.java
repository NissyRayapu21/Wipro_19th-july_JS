package Lab18aug;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

//priority,groups,Soft assert


public class Cart4 {
	

	 //  @Test(priority=0,groups= {"Sanity","Smoke"})

	   @Test(priority=0)

        public void phone() throws InterruptedException {
		ChromeOptions chromeOption = new ChromeOptions();
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver(chromeOption);
		driver.get("https://www.demoblaze.com/index.html");
		//Maximize the window
		//driver.manage().window().maximize();
		
		Thread.sleep(2000);
		WebElement phn1 = driver.findElement(By.xpath("//a[normalize-space()='Nokia lumia 1520']"));
		phn1.click();
		Thread.sleep(2000);
	
        WebElement add = driver.findElement(By.xpath("//a[normalize-space()='Add to cart']"));
        add.click();
        Thread.sleep(2000);
        Alert alt = driver.switchTo().alert();
		alt.accept();
         
    	WebElement cart1 = driver.findElement(By.xpath("//a[@id='cartur']"));
		cart1.click();
		Thread.sleep(2000);
     
		WebElement order = driver.findElement(By.xpath("//button[normalize-space()='Place Order']"));
		order.click();
		Thread.sleep(2000);
		WebElement name = driver.findElement(By.xpath("//input[@id='name']"));
		name.sendKeys("OMGJessy");
		Thread.sleep(2000);
		WebElement country = driver.findElement(By.xpath("//input[@id='country']"));
		country.sendKeys("India");
		Thread.sleep(2000);
		WebElement city = driver.findElement(By.xpath("//input[@id='city']"));
		city.sendKeys("Tirupati");
		Thread.sleep(2000);
		WebElement crd = driver.findElement(By.xpath("//input[@id='card']"));
		crd.sendKeys("1234 123 23");
		Thread.sleep(2000);
		WebElement month = driver.findElement(By.xpath("//input[@id='month']"));
		month.sendKeys("August");
		Thread.sleep(2000);
		WebElement year = driver.findElement(By.xpath("//input[@id='year']"));
		year.sendKeys("2025");
		Thread.sleep(2000);
		WebElement purchase = driver.findElement(By.xpath("//button[normalize-space()='Purchase']"));
		purchase.click();
		Thread.sleep(2000);

		System.out.println("phone grp smoke,sanity done");
		System.out.println("phone done");

		
		driver.quit();
	}
	
	//		@Test(priority=1,groups= {"Smoke"})

	@Test(priority=1)

        public void laptop() throws InterruptedException {
    		ChromeOptions chromeOption = new ChromeOptions();
    		WebDriverManager.chromedriver().setup();
    		WebDriver driver = new ChromeDriver(chromeOption);
    		driver.get("https://www.demoblaze.com/index.html");
    		
    		//soft Assert
    		String A=driver.getTitle();
    		System.out.println("Actual page title is : "+A);
    		String E="STORE";
    		SoftAssert soft=new SoftAssert();
    		soft.assertEquals(A, E);
        //laptop shopping
		WebElement laptop = driver.findElement(By.xpath("//a[3]"));
		laptop.click();
		Thread.sleep(2000);
		
		WebElement lap = driver.findElement(By.cssSelector("body > div:nth-child(6) > div:nth-child(1) > div:nth-child(2) > div:nth-child(1) > div:nth-child(2) > div:nth-child(1) > div:nth-child(2) > h4:nth-child(1) > a:nth-child(1)"));
		lap.click();
		Thread.sleep(2000);
	
        WebElement addToCartBtn = driver.findElement(By.xpath("//a[normalize-space()='Add to cart']"));
        addToCartBtn.click();
        
		Thread.sleep(2000);
		Alert alt = driver.switchTo().alert();
		alt.accept();
	
		//WebElement home = driver.findElement(By.xpath("//li[@class='nav-item active']//a[@class='nav-link']"));
		//home.click();
		Thread.sleep(2000);
		WebElement cart = driver.findElement(By.xpath("//a[@id='cartur']"));
		cart.click();
		Thread.sleep(2000);
	
		WebElement order = driver.findElement(By.xpath("//button[normalize-space()='Place Order']"));
		order.click();
		Thread.sleep(2000);
		WebElement name = driver.findElement(By.xpath("//input[@id='name']"));
		name.sendKeys("OMGJessy");
		Thread.sleep(2000);
		WebElement country = driver.findElement(By.xpath("//input[@id='country']"));
		country.sendKeys("India");
		Thread.sleep(2000);
		WebElement city = driver.findElement(By.xpath("//input[@id='city']"));
		city.sendKeys("Tirupati");
		Thread.sleep(2000);
		WebElement crd = driver.findElement(By.xpath("//input[@id='card']"));
		crd.sendKeys("1234 123 23");
		Thread.sleep(2000);
		WebElement month = driver.findElement(By.xpath("//input[@id='month']"));
		month.sendKeys("August");
		Thread.sleep(2000);
		WebElement year = driver.findElement(By.xpath("//input[@id='year']"));
		year.sendKeys("2025");
		Thread.sleep(2000);
		WebElement purchase = driver.findElement(By.xpath("//button[normalize-space()='Purchase']"));
		purchase.click();
		Thread.sleep(2000);

		System.out.println("laptop smoke grp done");

		System.out.println("laptop done");

		
		soft.assertAll();
		driver.quit();
	}

}

