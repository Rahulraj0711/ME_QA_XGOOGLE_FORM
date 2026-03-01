package demo.wrappers;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */
    public static void get(ChromeDriver driver, String url) {
        driver.get(url);
    }

    public static WebElement findElement(ChromeDriver driver, By by) {
        return driver.findElement(by);
    }

    public static List<WebElement> findElements(ChromeDriver driver, By by) {
        return driver.findElements(by);
    }

    public static void sendKeys(WebElement element, String text) {
        element.sendKeys(text);
    }

    public static void click(WebElement element) {
        element.click();
    }

    public static void advancedWait(ChromeDriver driver, int seconds, ExpectedCondition<?> condition) {
        WebDriverWait expWait=new WebDriverWait(driver, Duration.ofSeconds(seconds));
        expWait.until(condition);
    }
}
