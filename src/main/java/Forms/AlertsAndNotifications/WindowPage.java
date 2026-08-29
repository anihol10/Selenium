package Forms.AlertsAndNotifications;

import org.openqa.selenium.By;

import java.util.Set;

import static utilities.JavaScriptUtility.scrollToElementJS;

public class WindowPage extends AlertsFrameWindowsPage{


    private By newWindow = By.xpath("//button[@id='windowButton']");



    public void clickNewTab() {

        scrollToElementJS(newWindow);
        click(newWindow);

    }


    public void  switchToWindows() {

        String currentWindowHandle =  driver.getWindowHandle();

        Set<String> allWindowHandles = driver.getWindowHandles();

        for(String handles : allWindowHandles) {
            if(currentWindowHandle.equals(handles)){
                System.out.println("Current Window Handle : " + handles );
            } else{
                driver.switchTo().window(handles);
                System.out.println("Second Handle : " + handles);
            }





        }




    }





}
