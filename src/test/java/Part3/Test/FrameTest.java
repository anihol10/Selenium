package Part3.Test;

import org.testng.Assert;
import org.testng.annotations.Test;

import static Utilitites.SwitchToUtility.switchToDefaultContent;

public class FrameTest extends baseTest{


    @Test
    public void startFrameTest() {


        var frames = homePage.goToAlerts().goToFramePage();


        String expectedBigFrameText = "This is a sample page";
       // String ExpectedHeader = "Frames";


        String actualBigFrameText = frames.getFrameText();
       // String actualHeader = frames.getHeader();


        Assert.assertEquals(expectedBigFrameText, actualBigFrameText,
                "\n The text did not match");



//        Assert.assertEquals(ExpectedHeader, actualHeader,
//                "\n Headers do not match");


    }

    @Test
    public void smallFrameText() {

        var smallFrames = homePage.goToAlerts().goToFramePage();
        String actualSmallFrameText = smallFrames.getSmallFrameText();
        String expectedSmallFrameText = "This is a sample page";

        Assert.assertEquals(actualSmallFrameText, expectedSmallFrameText,
                "\n Actual and Expect small Frame text do not match\n" );

    }

    @Test
    public void headerTest() {


        var header = homePage.goToAlerts().goToFramePage();
       String actualHeaderText =  header.getHeader();
       String expectedHeaderTest = "Frames";

       Assert.assertEquals(actualHeaderText, expectedHeaderTest,
               "\n Header Texts do not match\n");




    }




}
