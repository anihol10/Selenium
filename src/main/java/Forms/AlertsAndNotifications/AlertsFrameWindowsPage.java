package Forms.AlertsAndNotifications;

import Forms.HomePage;
import org.openqa.selenium.By;

import static utilities.JavaScriptUtility.scrollToElementJS;

public class AlertsFrameWindowsPage extends HomePage {


private By alerts = By.xpath("//span[normalize-space()='Alerts']");
private By frames = By.xpath("//span[normalize-space()='Frames']");
private By windows = By.xpath("//span[normalize-space()='Browser Windows']");


public AlertMainPage followAlertPage() {

    scrollToElementJS(alerts);
    click(alerts);

    return new AlertMainPage();


}

public FramePage goToFramePage() {

    scrollToElementJS(frames);
    click(frames);

    return new FramePage();

}

public WindowPage goToWindowPage() {

    scrollToElementJS(windows);
    click(windows);

    return new WindowPage();



}








}
