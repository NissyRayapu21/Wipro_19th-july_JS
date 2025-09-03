package Cls19_20aug;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.LoggerHelper;


public class ReadFromDatabase {	
	private static final org.apache.logging.log4j.Logger log = LoggerHelper.getLogger(TestNG_LogTC.class);

 @Test
 
public void login() throws SQLException, ClassNotFoundException, InterruptedException {	
	
 //fetch the db url,password,username of my sql
	String dbURL="jdbc:mysql://localhost:3306/sam20";
	String username="root";
	String password="Nissy@21";
	//load the my sql driver file
	Class.forName("com.mysql.cj.jdbc.Driver");
    //connection
	Connection con=DriverManager.getConnection(dbURL, username, password);
	//statement created 
	Statement st=con.createStatement();
	//execute the queries
	String selectquery="select *from details;";
	//pass the selectquery to result
	ResultSet rs = st.executeQuery(selectquery);
	while (rs.next()) {
		String us = rs.getString("FirstName");
		String pd = rs.getString("LastName");
		
	    ChromeOptions chromeOptions = new ChromeOptions();
		WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(chromeOptions);
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        log.info("Invoking the browser");
        Thread.sleep(2000);
        
        //enter text in username field
       
        WebElement username1 = driver.findElement(By.xpath("//input[@placeholder='Username']"));
        username1.sendKeys(us);
    	log.info("Entering the username");
        //enter password field
        Thread.sleep(100);
        WebElement password1 = driver.findElement(By.xpath("//input[@name='password']"));
        password1.sendKeys(pd);
        log.info("Entering the password");
        //enter login button
        Thread.sleep(100);
        WebElement loginbutton  = driver.findElement(By.xpath("//button[@type = 'submit']"));
        loginbutton.click();
        
        Thread.sleep(100);
        log.info("Login Test Finished!");
        driver.quit();

}
 }
}
/*		private static final org.apache.logging.log4j.Logger log = LoggerHelper.getLogger(TestNGTestcase.class);
	@Test
	public void readfromDBTest() throws ClassNotFoundException, SQLException, InterruptedException {

	// fetch the db url , password and username of the my sql db 
		String dbURL = "jdbc:mysql://localhost:3306/2607wiprodb";
		String username = "root";
		String password = "root";
		Class.forName("com.mysql.cj.jdbc.Driver");

		// load the my sql driver file 
		// The line Class.forName("com.mysql.cj.jdbc.Driver"); in Java is used to explicitly load and register the MySQL JDBC driver within your Java application.
		// create a connection to the data base - connecting the database to java application
		// In JDBC (Java Database Connectivity), a Connection represents an active session between a Java application and a specific database
		Connection con = DriverManager.getConnection(dbURL,username,password);
		// create the statement object 
		//In JDBC (Java Database Connectivity), a Statement object is an interface used to execute SQL statements against a relational database. It serves as a fundamental component for interacting with databases from Java applications.
 
		
		Statement st = con.createStatement();

		String query = "select * from Persons";
		// pass the query to result set
		ResultSet rs = st.executeQuery(query);
		while (rs.next()) {
			String usrname = rs.getString("FirstName");
			String paswd = rs.getString("LastName");

			ChromeOptions chromeOptions = new ChromeOptions();
 
			WebDriverManager.chromedriver().setup();
 
			WebDriver driver = new ChromeDriver(chromeOptions);
 
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			// name locator 
			// enter text in username field 
			Thread.sleep(4000);
			log.info("Invoking the browser");

			WebElement us1 = driver.findElement(By.xpath("//input[@name = 'username']"));
			log.info("Entering the username");
			us1.sendKeys(usrname);
			Thread.sleep(4000);
			// enter text in password field
			WebElement pwd1 = driver.findElement
					(By.xpath("//input[@name = 'password']"));
			log.info("Entering the password");

			pwd1.sendKeys(paswd);
			// click on login button
			Thread.sleep(2000);
			WebElement loginbutton = driver.findElement
					(By.xpath("//button[@type = 'submit']"));

			loginbutton.click();
			Thread.sleep(2000);

		}				*/
