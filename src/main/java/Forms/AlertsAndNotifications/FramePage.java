package Forms.AlertsAndNotifications;

import org.openqa.selenium.By;

import static Utilitites.SwitchToUtility.switchToDefaultContent;
import static Utilitites.SwitchToUtility.switchToFrameString;

public class FramePage extends  AlertsFrameWindowsPage{


    private By BigFrameBox = By.xpath("//h1[@id='sampleHeading']");
    private String iFrame = "frame1";
    private By header = By.xpath("//h1[normalize-space()='Frames']");
    private By smallFrame = By.xpath("//h1[@id='sampleHeading']");
    private String iFrame2 = "frame2";


    public void switchToBigBox() {


        switchToFrameString(iFrame);

    }

    public String getFrameText() {

       // driver.switchTo().frame(iFrame);

        switchToBigBox();
        return find(BigFrameBox).getText();

    }

    public void switchToSmallBox() {
        switchToFrameString(iFrame2);
    }

    public String getSmallFrameText() {

        switchToSmallBox();
        String smallFrameText = find(smallFrame).getText();
        System.out.println(smallFrameText);
        switchToDefaultContent();

        return smallFrameText;


    }

    public String getHeader() {

        return find(header).getText();

    }








}
