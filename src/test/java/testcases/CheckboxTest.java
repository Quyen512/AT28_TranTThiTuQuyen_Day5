package testcases;
import actions.BaseTest;
import actions.elements.CheckboxPageAction;

public class CheckboxTest extends BaseTest {
    public static void main(String[] args) throws InterruptedException {
        CheckboxTest test = new CheckboxTest();
        test.runTest();
    }

    public void runTest() throws InterruptedException {
        openBrowser();

        CheckboxPageAction checkbox = new CheckboxPageAction(driver);

        checkbox.expandAll();
        checkbox.selectDesktop();

        String result = checkbox.getResultText();
        System.out.println("Kết quả hiển thị: " + result);

        quitBrowser();
    }
}
