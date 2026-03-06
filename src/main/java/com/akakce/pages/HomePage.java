package com.akakce.pages;

import com.akakce.base.BasePage;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class HomePage extends BasePage {

    // Arama kutusu
    private WebElement searchBox() {
        return wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.id("com.akakce.akakce:id/searchTextView")
        ));
    }

    // Arama kutusuna tıkla ve kelime yaz, sonra ara
    public void searchFor(String keyword) {
        searchBox().click();
        searchBox().sendKeys(keyword);
        driver.executeScript("mobile: pressKey",
                new java.util.HashMap<String, Object>() {{
                    put("keycode", 66);
                }}); // Enter tuşu
    }
}