package com.akakce.pages;

import com.akakce.base.BasePage;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.HashMap;

public class FilterPage extends BasePage {

    public void select4K() {
        // Çözünürlük Formatı görünene kadar swipe yap
        for (int i = 0; i < 5; i++) {
            try {
                driver.findElement(
                        AppiumBy.androidUIAutomator("new UiSelector().text(\"Çözünürlük Formatı\")")
                );
                break; // Bulundu, döngüden çık
            } catch (Exception e) {
                // Bulunamadı, swipe yap
                driver.executeScript("mobile: swipeGesture", new HashMap<String, Object>() {{
                    put("left", 0);
                    put("top", 1500);
                    put("width", 1080);
                    put("height", 500);
                    put("direction", "up");
                    put("percent", 0.25);
                }});
            }
        }

        // 4K'ya tıkla
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator("new UiSelector().text(\"4K\")")
        )).click();
    }

    // "Ürünleri Gör" butonu
    public void clickApplyFilter() {
        WebElement applyButton = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.id("com.akakce.akakce:id/apply")
        ));
        applyButton.click();
    }
}