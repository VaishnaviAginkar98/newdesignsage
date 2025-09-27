package base;


import java.time.Duration;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.ReadConfig;

//TestNG-style Selenium login test setup.

public class BaseTest {
	
	
	 // Read configuration values
    ReadConfig readconfig = new ReadConfig();

    public String BaseURL  = readconfig.getApplicationURL();
    public String UserName = readconfig.getUsername();
    public String Password = readconfig.getPassword();
    

    public static WebDriver driver;
    public static Logger logger;

    @BeforeMethod
    public void setup() {
        // Setup ChromeDriver automatically
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        // Browser settings
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Logging configuration
        logger = Logger.getLogger("sagesurfer");
        PropertyConfigurator.configure("src/test/resources/log4j.properties");

        logger.info("===== Browser Launched Successfully =====");

        // Navigate to URL
        driver.get(BaseURL);
        logger.info("Navigated to URL: " + BaseURL);
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
            logger.info("===== Browser Closed Successfully =====");
        }
    }
}


