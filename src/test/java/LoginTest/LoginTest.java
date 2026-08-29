package LoginTest;

import BaseTest.baseTest;
import Webpage.LoginPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends baseTest {



    @Test
    public void testLoginErrorMessage() {

    loginPage.setUsername("standard_user");
    loginPage.setPassword("secret_sauce");

        loginPage.click();


     




    }


















}
