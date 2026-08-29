package Part3.Test;

import org.testng.Assert;
import org.testng.annotations.Test;

import static Utilitites.SwitchToUtility.*;

public class alertTest extends baseTest{


    @Test
    public void AlertFrame() {

        String expectedText = "You entereddf ";

        String promptText = "jatt is Jatt";

        String expectTextFinal = expectedText + promptText;


        var alertPage = homePage.goToAlerts().followAlertPage();

        alertPage.clickPromptButton();
        setPrompt(promptText);
        acceptAlert();

        String actualText = alertPage.setExpectedResult();

        Assert.assertEquals(expectTextFinal, actualText,
                     "\n Text do not match \n" );



    }


    @Test
    public void confirmationTest() {


        var confirmTest = homePage.goToAlerts().followAlertPage();

        confirmTest.clickConfirmationButton();
        switchTo().alert().dismiss();

        String ActualText = confirmTest.getConfirmationResult();
        String ExpectedText = "You selectted Cancel";


        Assert.assertEquals(ExpectedText, ActualText,
                "\n Text do not match \n");








    }







}
