package interfaces;
import org.openqa.selenium.By;

public interface TextboxPageInterface {
    By Fullname = By.id("userName");
    By Email = By.id("userEmail");
    By CurrentAddress = By.id("currentAddress");
    By PermanentAddress = By.id("permanentAddress");
    By SubmitButton = By.id("submit");
}
