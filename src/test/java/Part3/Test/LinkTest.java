package Part3.Test;

import org.testng.annotations.Test;

public class LinkTest extends baseTest {

    @Test
    public void clickLinks() {


    var linkPage = homePage.goToElements().goToLinksPage();
    linkPage.clickBadRequest();


}







}
