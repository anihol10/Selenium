package Part3.Test;

import org.testng.annotations.Test;

public class DropDownTest extends baseTest {


    @Test
    public void dropDown() {



    var selectMenuPage = homePage.goToWidgets().goToSelectMenu();

    selectMenuPage.setStandardMulti("Volvo");
    selectMenuPage.setStandardMulti("Audi");


}











}
