package Webpage;

import BasePage.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {




    protected final By usernameField = By.id("user-name");
    //driver.findElement(By.name("abc"));

    protected final By passwordField = By.id("password");

    protected final By clickButton = By.id("login-button");


    protected final By errorMessage = By.cssSelector("#login_button_container h3");
            //driver.findElement(By.

    public void setUsername(String myInput) {


        set(usernameField, myInput);

    }

    public void setPassword(String myPassword) {

        set(passwordField, myPassword);


    }


    public void click() {

        click(clickButton);

    }


    public String getError(){

       return find(errorMessage).getText();

    }







}
