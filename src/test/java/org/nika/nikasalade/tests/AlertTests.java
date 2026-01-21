package org.nika.nikasalade.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.nika.nikasalade.pages.AlertPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AlertTests {

    private WebDriver driver;
    private AlertPage alertPage;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://demo.seleniumeasy.com/javascript-alert-box-demo.html"); // example site
        alertPage = new AlertPage(driver);
    }

    @Test
    public void alertTextboxTest() {
        alertPage.clickAlertButton();
        String alertText = alertPage.getAlertText();
        Assert.assertTrue(alertText.contains("Alert"), "Alert text mismatch");
        alertPage.acceptAlert();
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
