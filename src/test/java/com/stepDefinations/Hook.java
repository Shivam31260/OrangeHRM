package com.stepDefinations;

import com.base.DriverManager;
import com.context.TestContext;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hook {

    public Hook() {}

    @Before
    public void setup() {
        System.out.println("=============== [BEFORE SCENARIO] ===============");
        // Launch browser and navigate to OrangeHRM login page
        DriverManager.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        TestContext.initPages();
        
        System.out.println("Browser launched and pages initialized");
    }

    @After
    public void teardown(Scenario scenario) {
        System.out.println("=============== [AFTER SCENARIO] ===============");

        // Print error message if scenario failed
        if (scenario.isFailed()) {
            try {
                WebDriver driver = DriverManager.getDriver();
                By errorMessage = By.xpath("//p[contains(@class,'oxd-alert-content-text')]");
                String message = driver.findElement(errorMessage).getText();
                System.out.println("Captured error message: " + message);
            } catch (Exception e) {
                System.out.println("No error message found or page not loaded properly.");
            }
        }

        // Quit browser
        DriverManager.quitDriver();
        System.out.println("Browser closed");
    }
}