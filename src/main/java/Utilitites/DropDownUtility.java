package Utilitites;

import BasePage.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

public class DropDownUtility extends Utility {



    public static Select findDropDown(By locator) {


        //Select select = new Select("driver.findElementBy(Xpath("//select[@id='cars']");

        return new Select(driver.findElement(locator));





    }

    public static void selectByVisibleText(By locator, String text) {


        findDropDown(locator).selectByVisibleText(text);

        

    }








}
