package Forms;

import Utilitites.Utility;
import org.openqa.selenium.By;

import static utilities.JavaScriptUtility.scrollToElementJS;


public class WidgetPage extends HomePage{


    private final By SelectMenu = By.xpath("//span[normalize-space()='Select Menu']");
    private final By datePicker = By.xpath("//span[normalize-space()='Date Picker']");

    public SelectMenuPage goToSelectMenu() {

        scrollToElementJS(SelectMenu);
        click(SelectMenu);


        return new SelectMenuPage();

    }

    ////div[contains(@class,'react-datepicker__day react-datepicker__day--')][text()='25']

        public DatePicker goToDatePicker() {

            scrollToElementJS(datePicker);
            click(datePicker);

            return new DatePicker();


        }




    }







