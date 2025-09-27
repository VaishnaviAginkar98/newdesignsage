package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.By;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void validLoginTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(UserName, Password);  // Corrected case

        // Assert some post-login element is visible
        String welcomeText = driver.findElement(By.id("welcomeMessage")).getText();
        Assert.assertEquals(welcomeText, "Welcome!");
    }

    @Test(priority = 2)
    public void invalidLoginTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("wrongUser", "wrongPass");

        // Assuming LoginPage has this method
        String errorMsg = loginPage.getErrorMessage("loginErrorId");
        Assert.assertEquals(errorMsg, "Invalid credentials");
    }
}
