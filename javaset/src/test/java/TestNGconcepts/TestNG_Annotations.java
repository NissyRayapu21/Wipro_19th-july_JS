package TestNGconcepts;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNG_Annotations {
	
	@BeforeTest
	public void beforetest() {
		System.out.println("Added before test");
	}
	
	@AfterTest
	public void aftertest() {
		
		System.out.println("removed after test");
	}
	
	@BeforeClass

	public void beforeclass() {

		System.out.println("This is before class");

	}

 
	@AfterClass

	public void afterclass() {

		System.out.println("This is After class");

	}

	@BeforeSuite

	public void beforesuite() {

		System.out.println("THis is before suite");

	}

 
	@AfterSuite

	public void aftersuite() {

		System.out.println("This is after suite");

	}

	@BeforeMethod

	public void beforemethod() {

		System.out.println("This is before method");

	}

 
	@AfterMethod

	public void aftermethod() {

		System.out.println("This is after method");

	}

	@Test

	public void testcase1() {
 
		System.out.println("Testcase1 is executed");

	}
 
	@Test

	public void testcase2() {
 
		System.out.println("Testcase2 is executed");
 
	}
 
	@Test

	public void testcase3() {
 
		System.out.println("Testcase3 is executed");
 
	}	
 

}
