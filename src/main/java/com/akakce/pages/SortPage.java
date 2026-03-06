package com.akakce.pages;

import com.akakce.base.BasePage;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SortPage extends BasePage {

    // Sıralama butonuna tıkla
    public void clickSortButton() {
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.id("com.akakce.akakce:id/sortArea")
        )).click();
    }

    // "En Yüksek Fiyat" seçeneğine tıkla
    public void selectHighestPrice() {
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator("new UiSelector().text(\"En Yüksek Fiyat\")")
        )).click();
    }
}