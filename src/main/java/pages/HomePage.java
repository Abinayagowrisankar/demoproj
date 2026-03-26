package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class HomePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By moreMenu = By.xpath("//*[@id='headerNewVNavWrap']/nav/ul/li[5]/span");
    private final By usedCarsLink = By.linkText("Used Cars");
    private final By chennaiLink = By.xpath("//*[@id='popularCityList']/li[7]/a");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public HomePage open() {
        driver.get("https://www.zigwheels.com/");
        return this;
    }

    public HomePage hoverMore() {
        WebElement menu = wait.until(ExpectedConditions.visibilityOfElementLocated(moreMenu));
        new Actions(driver).moveToElement(menu).perform();
        return this;
    }

    public HomePage clickUsedCars() {
        WebElement usedCarsOption = wait.until(ExpectedConditions.elementToBeClickable(usedCarsLink));
        usedCarsOption.click();
        return this;
    }

    public HomePage clickChennaiViaJs() {
        WebElement chennai = wait.until(ExpectedConditions.elementToBeClickable(chennaiLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", chennai);
        return this;
    }
}