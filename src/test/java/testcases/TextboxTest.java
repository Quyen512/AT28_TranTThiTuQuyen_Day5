package testcases;
import actions.BaseTest;
import actions.elements.TextboxPageAction;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class TextboxTest extends BaseTest {

    public void runTest() throws InterruptedException {
        openBrowser();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement textBoxMenu = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Text Box']"))
        );
        textBoxMenu.click();

        TextboxPageAction action = new TextboxPageAction(driver);
        action.fillTextBox("Nguyen Van A", "user@example.com", "12 Nguyen Trai, HN", "34 Le Loi, HCM");
        scrollDown(200);
        action.clickSubmit();

        String output = action.getText(By.id("output"));
        System.out.println("Kết quả hiển thị: " + output);

        quitBrowser();
    }

    public static void main(String[] args) throws InterruptedException {
        new TextboxTest().runTest();
    }
}
