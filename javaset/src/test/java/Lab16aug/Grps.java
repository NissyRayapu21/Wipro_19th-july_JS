package Lab16aug;

import org.testng.annotations.Test;

public class Grps {

	    @Test(groups = {"Smoke"})
	    public void loginTest() {
	        System.out.println("This is Login Test,smoke");
	    }

	    @Test(groups = {"Regression"})
	    public void paymentTest() {
	        System.out.println("This is Payment Test,Regression");
	    }

	    @Test(groups = {"Smoke", "Regression"})
	    public void logoutTest() {
	        System.out.println("This is Logout Test,Smoke & Regression");
	    }
	}



