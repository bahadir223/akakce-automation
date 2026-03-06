package com.akakce.base;

import com.akakce.utils.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.HashMap;
import java.util.Map;

public abstract class BasePage {
    //tum page'lerin ortak methodlarini burada tutacagim
    // Her page sınıfı driver ve wait'e bu değişkenler üzerinden erişir
    protected AndroidDriver driver;
    protected WebDriverWait wait;

    public BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait = DriverManager.getWait();
    }

    protected void scrollToElement(By locator) {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        Map<String, Object> params = new HashMap<>();
        params.put("element", ((RemoteWebElement) element).getId());
        driver.executeScript("mobile: scrollIntoView", params);
    }
}

/*
```

        ---

        ## Neden `abstract`?
        ```
BasePage → direkt kullanılmaz
              ↓
HomePage extends BasePage → kullanılır
SearchResultPage extends BasePage → kullanılır

 */