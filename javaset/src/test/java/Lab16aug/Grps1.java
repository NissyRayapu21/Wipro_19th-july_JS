package Lab16aug;

import org.testng.annotations.Test;

public class Grps1 {
    @Test(groups = {"Sanity"})
    public void createUser() {
        System.out.println("Create User - Sanity");
    }

    @Test(groups = {"Regression"})
    public void updateUser() {
        System.out.println("Update User - Regression");
    }

    @Test(groups = {"Sanity", "Regression"})
    public void deleteUser() {
        System.out.println("Delete User - Sanity & Regression");
    }

    @Test(groups = {"Smoke"})
    public void viewUser() {
        System.out.println("View User - Smoke");
    }
}




