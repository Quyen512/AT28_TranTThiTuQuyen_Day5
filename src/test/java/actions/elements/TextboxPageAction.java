package actions.elements;

import org.openqa.selenium.WebDriver;
import actions.BasePage;
import static interfaces.TextboxPageInterface.*;

public class TextboxPageAction extends BasePage {
    public TextboxPageAction(WebDriver driver) {
        super(driver);
    }

    public void fillTextBox(String fullname, String email, String currentAddress, String permanentAddress) {
        type(Fullname, fullname);
        type(Email, email);
        type(CurrentAddress, currentAddress);
        type(PermanentAddress, permanentAddress);
    }

    public void clickSubmit() {
        click(SubmitButton);
    }
}
