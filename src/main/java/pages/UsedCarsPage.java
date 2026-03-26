package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class UsedCarsPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By popularModelsLabels = By.xpath("//ul[contains(@class,'popularModels')]/li/label");
    private final By fallbackModelsLabels = By.xpath("//ul[contains(@class,'usedCarMakeModelList')]/li/label");

    public UsedCarsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public List<String> getPopularModelsInChennai() {
        // Try primary list
        List<WebElement> models = driver.findElements(popularModelsLabels);
        // Fallback if empty (same as your original)
        if (models.isEmpty()) {
            models = driver.findElements(fallbackModelsLabels);
        }

        List<String> names = new ArrayList<>();
        for (WebElement model : models) {
            String t = model.getText().trim();
            if (!t.isEmpty()) {
                names.add(t);
            }
        }
        return names;
    }
}