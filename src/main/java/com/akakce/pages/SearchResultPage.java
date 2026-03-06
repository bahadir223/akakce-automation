package com.akakce.pages;

import com.akakce.base.BasePage;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class SearchResultPage extends BasePage {


    public void clickFilterButton() {
        // Önce scroll yaparak elementi bul
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollIntoView(new UiSelector().resourceId(\"com.akakce.akakce:id/filterArea\"))"
        ));

        // Sonra tekrar bul ve tıkla
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.id("com.akakce.akakce:id/filterArea")
        )).click();
    }

    public void clickProductByIndex(int index) {
        List<String> seenBounds = new ArrayList<>();
        int totalSeen = 0;

        for (int scroll = 0; scroll < 20; scroll++) {
            List<WebElement> products = driver.findElements(
                    AppiumBy.id("com.akakce.akakce:id/cellContainer"));

            for (WebElement product : products) {
                String bounds = product.getAttribute("bounds");
                if (!seenBounds.contains(bounds)) {
                    seenBounds.add(bounds);
                    totalSeen++;
                    if (totalSeen == index) {
                        product.click();
                        return;
                    }
                }
            }

            // Swipe yap
            driver.executeScript("mobile: swipeGesture", new HashMap<String, Object>() {{
                put("left", 0);
                put("top", 1200);
                put("width", 1080);
                put("height", 800);
                put("direction", "up");
                put("percent", 0.3);
            }});
        }
    }
}
