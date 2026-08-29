package Webpage;

import BasePage.BasePage;
import org.openqa.selenium.By;

public class ProductsPage extends BasePage {


    protected final By header = By.cssSelector("//span[text() = 'Products']");


    public boolean isProductsPageDisplayed(){
        return find(header).isDisplayed();
    }


}
