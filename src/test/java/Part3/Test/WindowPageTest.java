package Part3.Test;

import org.testng.Assert;
import org.testng.annotations.Test;

import static Utilitites.SwitchToUtility.getUrl;

public class WindowPageTest extends baseTest{



    @Test
    public void windowsTest() {

        var windowsPage = homePage.goToAlerts().goToWindowPage();

        windowsPage.clickNewTab();
        windowsPage.switchToWindows();

        String actualUrl = getUrl();
        String expectedUrl = "https://demoqa.com/sample";
        Assert.assertEquals(actualUrl, expectedUrl,
                "\nActual and expected url do not match\n");



    }










}
