package Forms;

import BasePage.BasePage;
import Forms.AlertsAndNotifications.AlertsFrameWindowsPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static utilities.JavaScriptUtility.scrollToElementJS;

public class HomePage extends BasePage {



    private final By formsCard = By.xpath("//h5[text()='Forms']");
    private final By elementCard = By.xpath("//h5[normalize-space()='Elements']");
    private final By widgets = By.xpath("//h5[normalize-space()='Widgets']");
    private final By alertPage = By.xpath("//h5[normalize-space()='Alerts, Frame & Windows']");

//    @Override
//    public void setDriver(WebDriver driver) {
//        this.driver = driver;
//    }


    public FormsPage goToForms() {

        scrollToElementJS(formsCard);
        click(formsCard);

        return new FormsPage();



    }

    public ElementPage goToElements() {

        scrollToElementJS(elementCard);
        click(elementCard);
       return new ElementPage();

    }


    public WidgetPage goToWidgets() {

        scrollToElementJS(widgets);
        click(widgets);

        return new WidgetPage();

    }

    public AlertsFrameWindowsPage goToAlerts() {

        scrollToElementJS(alertPage);
        click(alertPage);

        return new AlertsFrameWindowsPage();

    }








}
