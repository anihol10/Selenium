package Forms;

import org.openqa.selenium.By;

import static utilities.JavaScriptUtility.scrollToElementJS;

public class LinksPage extends ElementPage{

    private By badRequest = By.id("bad-request");


    public void clickBadRequest() {

        delay(2000);
        scrollToElementJS(badRequest);
        click(badRequest);


    }





}
