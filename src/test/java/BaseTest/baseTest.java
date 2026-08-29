package BaseTest;

import Webpage.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class baseTest {


    protected WebDriver driver;
    protected LoginPage loginPage;

    protected String url = "https://www.saucedemo.com/";


    @BeforeClass
    public void loadApplication() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(url);

        loginPage = new LoginPage();
        loginPage.setDriver(driver);





    }












//    protected WebDriver driver;
//    protected LoginPage loginPage;
//
//    private final String url = "https://www.saucedemo.com";
//
//    @BeforeClass
//    public void setUp() {
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get(url);
//
//        loginPage = new LoginPage();
//        loginPage.setDriver(driver);
//    }
//
//    @AfterClass
//    public void tearDown() {
//    //    driver.quit();
//    }
}