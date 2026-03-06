package com.akakce.utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class DriverManager {
    // Bu sınıfın tek görevi: Appium driver'ı bir kez başlatmak ve her yerden aynı driver'a erişmek.
    // ─────────────────────────────────────────────────────────
    // Tek bir driver instance tutuyoruz (Singleton)
    // ─────────────────────────────────────────────────────────
    private static AndroidDriver driver;
    private static WebDriverWait wait;

    // ─────────────────────────────────────────────────────────
    // Driver'a her yerden bu metod ile erişilir.
    // Eğer driver yoksa önce oluşturur, varsa direkt döner.
    // ─────────────────────────────────────────────────────────
    public static AndroidDriver getDriver() {
        if (driver == null) {
            initDriver();
        }
        return driver;
    }

    // ─────────────────────────────────────────────────────────
    // ExplicitWait'e her yerden bu metod ile erişilir.
    // ─────────────────────────────────────────────────────────
    public static WebDriverWait getWait() {
        if (wait == null) {
            wait = new WebDriverWait(
                    getDriver(),
                    Duration.ofSeconds(ConfigReader.getInt("EXPLICIT_WAIT"))
            );
        }
        return wait;
    }

    // ─────────────────────────────────────────────────────────
    // Asıl driver başlatma işlemi burada yapılır.
    // config.properties'den okuyarak AndroidDriver oluşturur.
    // ─────────────────────────────────────────────────────────
    private static void initDriver() {

        // Appium'a hangi cihazda, hangi uygulamayı açacağını söylüyoruz
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName(ConfigReader.get("PLATFORM_NAME"));
        options.setPlatformVersion(ConfigReader.get("PLATFORM_VERSION"));
        options.setDeviceName(ConfigReader.get("DEVICE_NAME"));
        options.setAppPackage(ConfigReader.get("APP_PACKAGE"));
        options.setAppActivity(ConfigReader.get("APP_ACTIVITY"));

        // İzinleri otomatik ver (konum, bildirim vs.)
        options.setAutoGrantPermissions(true);

        // Her test başında uygulamayı sıfırdan aç
        options.setNoReset(false);

        // Appium'a bağlan ve driver'ı başlat
        try {
            URL appiumUrl = new URL(ConfigReader.get("APPIUM_URL"));
            driver = new AndroidDriver(appiumUrl, options);

            // ImplicitWait: Her element aramasında bu kadar bekle
            driver.manage().timeouts()
                    .implicitlyWait(Duration.ofSeconds(ConfigReader.getInt("IMPLICIT_WAIT")));

        } catch (MalformedURLException e) {
            throw new RuntimeException("Appium URL hatalı! config.properties kontrol et. URL: "
                    + ConfigReader.get("APPIUM_URL"), e);
        }
    }

    // ─────────────────────────────────────────────────────────
    // Test bitince driver'ı kapat.
    // Cucumber'ın @After hook'undan çağrılacak.
    // ─────────────────────────────────────────────────────────
    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
            wait = null;
        }
    }
}