package tests;

import org.testng.annotations.Test;
import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() throws InterruptedException {
        LoginPage lp = new LoginPage(driver);
        lp.login("Admin", "admin123");
        Thread.sleep(3000);
        System.out.println("Login Test Executed Successfully");
    }
}