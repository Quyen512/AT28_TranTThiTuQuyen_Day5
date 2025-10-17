package actions.elements;

import actions.BasePage;
import org.openqa.selenium.WebDriver;
import static interfaces.RadiobuttonPageInterface.yesOption;

public class RadiobuttonPageAction extends BasePage {
    public RadiobuttonPageAction(WebDriver driver) {
        super(driver);
    }

    public void clickRadio() {
        click(yesOption);
    }
}