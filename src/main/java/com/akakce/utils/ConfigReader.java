package com.akakce.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    // Bu sınıfın tek görevi: config.properties dosyasını okuyup, istenen değeri döndürmek.
    // ─────────────────────────────────────────────────────────
    // Properties nesnesi — dosyayı bir kez okur, hep bellekte tutar
    // ─────────────────────────────────────────────────────────
    private static Properties properties;

    private static final String CONFIG_PATH = "src/test/resources/config.properties";

    // ─────────────────────────────────────────────────────────
    // static block: Sınıf ilk yüklendiğinde otomatik çalışır.
    // Dosyayı bir kez okur, tekrar tekrar okumaz.
    // ─────────────────────────────────────────────────────────
    static {
        try {
            FileInputStream fis = new FileInputStream(CONFIG_PATH);
            properties = new Properties();
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException(
                    "config.properties bulunamadı! Şu path'e bak: " + CONFIG_PATH, e
            );
        }
    }

    // ─────────────────────────────────────────────────────────
    // String değer döndürür
    // Kullanım: ConfigReader.get("DEVICE_NAME") → "emulator-5554"
    // ─────────────────────────────────────────────────────────
    public static String get(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException(
                    "'" + key + "' anahtarı config.properties içinde bulunamadı!"
            );
        }
        return value.trim();
    }

    // ─────────────────────────────────────────────────────────
    // Integer değer döndürür
    // Kullanım: ConfigReader.getInt("EXPLICIT_WAIT") → 20
    // ─────────────────────────────────────────────────────────
    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }
}