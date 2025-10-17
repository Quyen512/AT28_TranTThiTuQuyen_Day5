package interfaces;
import org.openqa.selenium.By;

public interface CheckboxPageInterface {
    // Locators cho các phần tử
    By EXPAND_ALL_BUTTON = By.xpath("//button[@title='Expand all']");
    By DESKTOP_CHECKBOX = By.xpath("//span[@class='rct-title' and text()='Desktop']");
    By HOME_CHECKBOX = By.xpath("//span[@class='rct-title' and text()='Home']");
    By RESULT_TEXT = By.id("result");
}
