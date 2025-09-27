package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.ReadConfig;

public class LoginPage {
	

	    WebDriver driver;
	    // ====== Locators from config ======
	    ReadConfig config = new ReadConfig();
	    By txtUsername = By.id(config.getLocator("usernameFieldId"));
	    By txtPassword = By.id(config.getLocator("passwordFieldId"));
	    By btnLogin    = By.id(config.getLocator("loginButtonId"));
	    // ====== Constructor ======
	    public LoginPage(WebDriver driver) {
	        this.driver = driver;
	    }


	    // ====== Actions ======
	    public void setUsername(String username) {
	        driver.findElement(txtUsername).clear();
	        driver.findElement(txtUsername).sendKeys(username);
	    }

	    public void setPassword(String password) {
	        driver.findElement(txtPassword).clear();
	        driver.findElement(txtPassword).sendKeys(password);
	    }

	    public void clickLogin() {
	        driver.findElement(btnLogin).click();
	    }
	    public String getErrorMessage(String errorId) {
	        return driver.findElement(By.id(errorId)).getText();
	    }
	    // ====== Combined Action ======
	    public void login(String username, String password) {
	        setUsername(username);
	        setPassword(password);
	        clickLogin();
	    }
	}
