package Forms;

import org.openqa.selenium.By;

import static Utilitites.DropDownUtility.selectByVisibleText;
import static utilities.JavaScriptUtility.scrollToElementJS;

public class DatePicker extends WidgetPage{


    protected By datePickerField = By.xpath("//input[@id='datePickerMonthYearInput']");
    protected By selectMonth = By.xpath("//select[@class='react-datepicker__month-select']");
    protected By selectYear = By.xpath("//select[@class='react-datepicker__year-select']");



    public void pickByDay(String day) {

        By selectDate = By.xpath("//div[contains(@class,'react-datepicker__day react-datepicker__day--')][text()='"
                +day+"']\n");

        click(selectDate);


    }


    public void clickDatePickerField() {

        scrollToElementJS(datePickerField);
        click(datePickerField);
    }


    public void selectByMonth(String text) {

        clickDatePickerField();
        selectByVisibleText(selectMonth, text);

    }


    public void selectByYear(String text) {

        selectByVisibleText(selectYear, text);

    }

















}
