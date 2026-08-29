package Forms;

import BasePage.BasePage;
import org.openqa.selenium.By;

import static utilities.JavaScriptUtility.scrollToElementJS;

public class FormsPage extends HomePage {


    private By practiceFormMenuItem = By.xpath("//span[normalize-space()='Practice Form']");



    public PracticeFormPage clickPracticeForm() {
        scrollToElementJS(practiceFormMenuItem);
        click(practiceFormMenuItem);

        return new PracticeFormPage();



    }







}
