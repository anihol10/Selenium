package Forms;

import org.openqa.selenium.By;

import static utilities.JavaScriptUtility.scrollToElementJS;

public class ElementPage extends HomePage{


    private By links = By.xpath("//span[normalize-space()='Links']");


    public LinksPage goToLinksPage() {
        scrollToElementJS(links);
        click(links);
        return new LinksPage();



    }













}
