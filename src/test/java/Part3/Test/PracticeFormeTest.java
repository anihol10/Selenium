package Part3.Test;

import org.testng.annotations.Test;

import static utilities.JavaScriptUtility.scrollToElementJS;

public class PracticeFormeTest extends baseTest{


    @Test
    public void testPracticeForm() {


        var practiceWebPage =   homePage.goToForms().clickPracticeForm();

        practiceWebPage.setLName("Nihol");
        practiceWebPage.isSportCheckBoxButtonSelected();
        practiceWebPage.isMusicCheckBoxButtonSelected();
        practiceWebPage.isReadingCheckBoxButtonSelected();

        




    }




}
