package actions.elements;
import actions.BasePage;
import interfaces.CheckboxPageInterface;
import org.openqa.selenium.WebDriver;

import static interfaces.CheckboxPageInterface.*;

public class CheckboxPageAction extends BasePage {

    public CheckboxPageAction(WebDriver driver) {
        super(driver);
    }

    // Click mở toàn bộ cây thư mục
    public void expandAll() {
        click(EXPAND_ALL_BUTTON);
    }

    // Tick chọn Desktop
    public void selectDesktop() {
        click(DESKTOP_CHECKBOX);
    }

    // Tick chọn Home
    public void selectHome() {
        click(HOME_CHECKBOX);
    }

    // Lấy kết quả hiển thị sau khi chọn
    public String getResultText() {
        return getText(RESULT_TEXT);
    }
}