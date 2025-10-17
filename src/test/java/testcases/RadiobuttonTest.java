package testcases;
import actions.BaseTest;
import actions.elements.RadiobuttonPageAction;
import org.openqa.selenium.By;

public class RadiobuttonTest extends BaseTest {
    public static void main(String[] args) throws InterruptedException {
        RadiobuttonTest test = new RadiobuttonTest();
        test.runTest();
    }

    public void runTest() throws InterruptedException {
        openBrowser();

        scrollDown(400);
        Thread.sleep(1000);

        driver.findElement(By.xpath("//span[text()='Radio Button']")).click();
        Thread.sleep(1000);

        RadiobuttonPageAction radio = new RadiobuttonPageAction(driver);
        radio.clickRadio();

        quitBrowser();
    }
}
