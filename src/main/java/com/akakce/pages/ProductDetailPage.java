package com.akakce.pages;

import com.akakce.base.BasePage;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductDetailPage extends BasePage {

    // Ürüne Git butonu
    public void clickGoToProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.id("com.akakce.akakce:id/detailBtnTextView")
        )).click();
    }

    // Satıcıya Git butonunun görüntülendiğini doğrula
    public boolean isSaticiayaGitDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(
                    AppiumBy.androidUIAutomator("new UiSelector().text(\"Satıcıya Git\")")
            )).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}