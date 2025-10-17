package actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BasePage {
    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    public void openUrl(String url) {
        driver.get(url);
    }

    public void type(By location, String text) {
        WebElement element = driver.findElement(location);
        element.clear();
        element.sendKeys(text);
    }

    public void click(By location) {
        driver.findElement(location).click();
    }

    public String getText(By location) {
        return driver.findElement(location).getText();
    }

    public String getTextRadio(String xpath) {
        return driver.findElement(By.xpath(xpath)).getText();
    }
}
