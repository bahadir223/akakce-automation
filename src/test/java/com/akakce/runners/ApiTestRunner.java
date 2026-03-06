package com.akakce.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features/booking.feature",
        glue = "com.akakce.steps",
        plugin = {"pretty", "json:target/booking-cucumber.json", "html:target/booking-reports.html"}
)
public class ApiTestRunner {
}