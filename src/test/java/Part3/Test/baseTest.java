package Part3.Test;

import Forms.HomePage;
import Forms.PracticeFormPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import static Utilitites.Utility.setUtilityDriver;

public class baseTest {

    private WebDriver driver;
    protected HomePage homePage;
    protected PracticeFormPage practicePage;

    private final String DEMOQA_URL = "https://demoqa.com/";

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @BeforeMethod
    public void loadApplication() {
        driver.get(DEMOQA_URL);

        homePage = new HomePage();

        // HomePage inherits setDriver() from BasePage
        homePage.setDriver(driver);

        // Gives the same driver to utility classes
        setUtilityDriver(driver);
    }

    @AfterClass
    public void tearDown() {
//        if (driver != null) {
//            driver.quit();
//        }
    }



}
