package Forms;

import org.openqa.selenium.By;

import static Utilitites.DropDownUtility.selectByVisibleText;
import static utilities.JavaScriptUtility.scrollToElementJS;

public class SelectMenuPage extends WidgetPage{



    private final By selectDrop = By.xpath("//select[@id='cars']");



    public void setStandardMulti(String text) {

        scrollToElementJS(selectDrop);
        selectByVisibleText(selectDrop, text);



    }










}
