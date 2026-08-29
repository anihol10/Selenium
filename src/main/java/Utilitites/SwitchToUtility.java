package Utilitites;

import org.openqa.selenium.WebDriver;

public class SwitchToUtility extends Utility{


   public static WebDriver.TargetLocator switchTo() {

       return driver.switchTo();
   }

    public static String getAlertText() {

        return switchTo().alert().getText();

    }

    public static void acceptAlert() {

        switchTo().alert().accept();

    }

    public static void setPrompt(String text) {

        switchTo().alert().sendKeys(text);
    }

    public static void switchToFrameString(String value) {
         switchTo().frame(value);

    }

    public static void switchToDefaultContent() {

       switchTo().defaultContent();

    }



    public static String getUrl() {
        return driver.getCurrentUrl();
    }












}
