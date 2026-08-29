package Forms;

import org.openqa.selenium.By;

import static utilities.JavaScriptUtility.clickJS;
import static utilities.JavaScriptUtility.scrollToElementJS;

public class PracticeFormPage extends HomePage{


private By name = By.id("firstName");
private By lastName = By.id("lastName");
private By clickPage = By.id("submit");

private By sportCheckBoxButton = By.id("hobbies-checkbox-1");
private By readingCheckBoxButton = By.id("hobbies-checkbox-2");
private By musicCheckBoxButton = By.id("hobbies-checkbox-3");


public void isSportCheckBoxButtonSelected() {

    if (!find(sportCheckBoxButton).isSelected()) {
        clickJS(sportCheckBoxButton);

    }


}


public void isReadingCheckBoxButtonSelected() {

    if (!find(readingCheckBoxButton).isSelected()) {
        clickJS(readingCheckBoxButton);

    }
}


public void isMusicCheckBoxButtonSelected() {

    if (!find(musicCheckBoxButton).isSelected()) {
        clickJS(musicCheckBoxButton);

    }

}




public void setUsername(String uname) {

    set(name, "uname");

}


public void setLName(String lName) {

    set(lastName, lName);
}


    public void click() {

    scrollToElementJS(clickPage);

    click(clickPage);


}












}
