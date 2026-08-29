package Part3.Test;

import org.testng.annotations.Test;

public class dateTest extends baseTest{


    @Test
    public void pickDate() {

        var datePicker = homePage.goToWidgets().goToDatePicker();
        datePicker.selectByMonth("August");
        datePicker.selectByYear("1999");
        datePicker.pickByDay("21");




    }








}
