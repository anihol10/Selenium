package BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BasePage {

   protected static WebDriver driver;


    public WebElement find(By locator) {

       return driver.findElement(locator);
    }


    public void set(By locator, String keys) {

            find(locator).sendKeys(keys);

    }

    public void click(By locator) {
        find(locator).click();
    }


    public void setDriver(WebDriver driver) {
        BasePage.driver = driver;
    }

    public static void delay(int milliseconds) {

        try{
            Thread.sleep(milliseconds);
        }
        catch(InterruptedException exc) {
            exc.printStackTrace();
        }
    }





}
