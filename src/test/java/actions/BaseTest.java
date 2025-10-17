package actions;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTest {
    protected WebDriver driver;

    // Hàm khởi tạo trình duyệt
    public void openBrowser() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.navigate().to("https://demoqa.com/");
        Thread.sleep(1500);

        // Cuộn trang xuống 400px để thấy phần Elements
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,400)");
        Thread.sleep(800);

        // Click vào mục Elements trên trang chính
        WebElement elementsCard = driver.findElement(By.xpath("//h5[text()='Elements']"));
        elementsCard.click();
        Thread.sleep(800);
    }

    // Đóng trình duyệt khi hoàn tất
    public void quitBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    // Hàm tiện ích cuộn trang theo pixel
    public void scrollDown(int pixelValue) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0," + pixelValue + ")");
    }
}
