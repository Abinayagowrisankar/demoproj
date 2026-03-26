package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class UpcomingBikesPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By accountIcon = By.xpath("//div[contains(@class,'zw-icon-my-account')]");
    private final By loginContainer = By.xpath("//div[contains(@class,'newgf-login')][2]");
    private final By googleOption = By.xpath("//span[text()='Google']");

    private final By upcomingHondaLink = By.cssSelector("a[title='upcoming Honda bikes']");
    private final By modelItems = By.cssSelector("#modelList li");
    private final By bikeName = By.cssSelector(".lnk-hvr.block.of-hid.h-height.txt-ulne");
    private final By bikePrice = By.cssSelector(".b.fnt-15");
    private final By bikeLaunch = By.cssSelector(".clr-try.fnt-14");

    public UpcomingBikesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public UpcomingBikesPage open() {
        driver.get("https://www.zigwheels.com/upcoming-bikes");
        return this;
    }

    // ===== Login header bits (exactly like your first script) =====
    public UpcomingBikesPage clickAccountIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(accountIcon)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginContainer));
        return this;
    }

    public UpcomingBikesPage clickGoogleLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(googleOption)).click();
        return this;
    }

    // ===== Honda upcoming list (exactly like your third script) =====
    public UpcomingBikesPage openUpcomingHonda() {
        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(upcomingHondaLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", link);
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(modelItems));
        return this;
    }

    public static class BikeRow {
        public final String name;
        public final String price;
        public final String launch;

        public BikeRow(String name, String price, String launch) {
            this.name = name;
            this.price = price;
            this.launch = launch;
        }
    }

    public List<BikeRow> getHondaBikesUnder4L() {
        List<WebElement> rows = driver.findElements(modelItems);
        List<BikeRow> out = new ArrayList<>();

        for (WebElement b : rows) {
            try {
                String name = b.findElement(bikeName).getText();
                String price = b.findElement(bikePrice).getText();
                String launch = b.findElement(bikeLaunch).getText();

                double numericPrice = -1;

                if (price.contains("Lakh")) {
                    String numberPart = price.substring(price.indexOf("Rs.") + 3, price.indexOf("Lakh")).trim();
                    numericPrice = Double.parseDouble(numberPart) * 100000;
                } else if (price.contains("Rs")) {
                    String numberPart = price.substring(price.indexOf("Rs.") + 3).trim();
                    numberPart = numberPart.replaceAll(",", "").replaceAll("[^0-9]", "");
                    if (!numberPart.isEmpty()) {
                        numericPrice = Double.parseDouble(numberPart);
                    }
                }

                if (numericPrice > 0 && numericPrice < 400000) {
                    out.add(new BikeRow(name, price, launch));
                }
            } catch (NoSuchElementException ignored) {
            }
        }
        return out;
    }
}
