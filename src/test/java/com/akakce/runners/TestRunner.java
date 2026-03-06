package com.akakce.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        // Feature dosyalarının yolu
        features = "src/test/resources/features",

        // Step tanımlarının bulunduğu paket
        glue = "com.akakce.steps",

        // Konsola düzgün çıktı için
        plugin = {"pretty", "json:target/cucumber.json", "html:target/cucumber-reports.html"},

        // Eşleşmeyen step'leri göster
        dryRun = false
)
public class TestRunner {
    // Burası boş kalır, @CucumberOptions her şeyi yönetir
}