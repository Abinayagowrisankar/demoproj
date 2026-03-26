package tests;

import base.BaseTest;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.testng.annotations.Test;
import pages.*;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class ZigWheelsTests extends BaseTest {

    // === Test 1: Your Google login flow (from "project" class) ===
    @Test
    public void googleLoginShouldCaptureRejectionScreenshot() throws IOException {
        UpcomingBikesPage upcoming = new UpcomingBikesPage(driver).open();
        upcoming.clickAccountIcon().clickGoogleLogin();

        String parentWindow = driver.getWindowHandle();
        GoogleAuthPage google = new GoogleAuthPage(driver);
        google.switchToNewWindowFrom(parentWindow);
        google.enterEmail("aa").clickNextAndAwait();

        // Keep same screenshot name/location as your original
        File ss = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(ss, new File("./loginReject.png"));
    }

    // === Test 2: Your "miniProject" flow (Used cars → Chennai models) ===
    @Test
    public void printPopularUsedCarModelsInChennai() throws InterruptedException {
        HomePage home = new HomePage(driver).open()
                .hoverMore()
                .clickUsedCars()
                .clickChennaiViaJs();

        UsedCarsPage usedCars = new UsedCarsPage(driver);
        List<String> models = usedCars.getPopularModelsInChennai();

        System.out.println("Popular Used Car Models in Chennai:- ");
        for (String m : models) {
            System.out.println(m);
        }

        Thread.sleep(2000);
        driver.navigate().to("https://www.zigwheels.com/");  // preserved from your code
    }

    // === Test 3: Your "bike" flow (Upcoming Honda under 4L) ===
    @Test
    public void printUpcomingHondaBikesUnderFourLakhs() {
        UpcomingBikesPage upcoming = new UpcomingBikesPage(driver).open()
                .openUpcomingHonda();
        System.out.println("Honda bikes under 4 lakhs:-");
        List<UpcomingBikesPage.BikeRow> list = upcoming.getHondaBikesUnder4L();
        for (UpcomingBikesPage.BikeRow r : list) {
            System.out.println(r.name + " | " + r.price + " | " + r.launch);
        }
    }
}
