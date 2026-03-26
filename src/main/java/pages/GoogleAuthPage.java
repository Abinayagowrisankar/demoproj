package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.Set;

public class GoogleAuthPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Keeping your exact locators from the original login script
    private final By emailField = By.id("identifierId");
    private final By nextButton = By.xpath("//button[@class='VfPpkd-LgbsSe VfPpkd-LgbsSe-OWXEXe-k8QpJ VfPpkd-LgbsSe-OWXEXe-dgl2Hf nCP5yc AjY5Oe DuMIQc LQeN7 BqKGqe Jskylb TrZEUc lw1w4b']");
    private final By someGoogleElement = By.className("VfPpkd-RLmnJb"); // as in your wait

    public GoogleAuthPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void switchToNewWindowFrom(String parentWindow) {
        // Wait until another window appears
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> d.getWindowHandles().size() > 1);
        Set<String> all = driver.getWindowHandles();
        for (String w : all) {
            if (!w.equals(parentWindow)) {
                driver.switchTo().window(w);
                break;
            }
        }
    }

    public GoogleAuthPage enterEmail(String email) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
        field.sendKeys(email);
        return this;
    }

    public GoogleAuthPage clickNextAndAwait() {
        driver.findElement(nextButton).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(someGoogleElement));
        return this;
    }
}
