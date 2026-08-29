package Forms.AlertsAndNotifications;

import org.openqa.selenium.By;

import static utilities.JavaScriptUtility.scrollToElementJS;

public class AlertMainPage extends AlertsFrameWindowsPage{


    private By clickAlert = By.xpath("//button[@id='alertButton']");
    private By promptButton = By.xpath("//button[@id='promtButton']");
    private By expectedResult = By.xpath("//span[@id='promptResult']");
    private By confirmationButton = By.xpath("//button[@id='confirmButton']");
    private By confirmationResult = By.xpath("//span[@id='confirmResult']");


    public String setExpectedResult() {

        return find(expectedResult).getText();

    }

    public void clickConfirmationButton() {

        scrollToElementJS(confirmationButton);
        click(confirmationButton);

    }

    public String getConfirmationResult() {

        return find(confirmationResult).getText();
    }


    public void clickPromptButton() {

        scrollToElementJS(promptButton);
        click(promptButton);
    }


    public void clickMe() {

        scrollToElementJS(clickAlert);
        click(clickAlert);


    }





}
