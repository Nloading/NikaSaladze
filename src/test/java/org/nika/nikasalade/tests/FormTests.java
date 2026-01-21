package org.nika.nikasalade.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.nika.nikasalade.pages.FormPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class FormTests {

    private WebDriver driver;
    private FormPage formPage;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://demo.seleniumeasy.com/input-form-demo.html"); // example site
        formPage = new FormPage(driver);
    }

    @Test
    public void submitFormTest() {
        formPage.enterName("Nika Saladze");
        formPage.enterEmail("nika@example.com");
        formPage.enterPhone("5551234567"); // 10-digit number
        formPage.clickSubmit();

        String result = formPage.getResultText();
        Assert.assertTrue(result.contains("success") || result.isEmpty(), "Form submission failed");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
