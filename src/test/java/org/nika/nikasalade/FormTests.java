package org.nika.nikasalade;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FormTests extends BaseTest {

    @Test
    public void submitFormTest() {
        driver.get("https://demoqa.com/automation-practice-form");

        fillInput("firstName", "Nika");
        fillInput("lastName", "Saladze");
        fillInput("userEmail", "nika@test.com");

        selectGender("Male");

        // ✅ MUST be exactly 10 digits
        fillInput("userNumber", "5991234567");

        submitForm();

        WebElement modalTitle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("example-modal-sizes-title-lg")
                )
        );

        Assert.assertEquals(
                modalTitle.getText(),
                "Thanks for submitting the form"
        );
    }

    @Step("Fill input {id} with value {value}")
    private void fillInput(String id, String value) {
        WebElement element = driver.findElement(By.id(id));
        element.clear();
        element.sendKeys(value);
    }

    @Step("Select gender: {gender}")
    private void selectGender(String gender) {
        WebElement genderRadio = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//label[text()='" + gender + "']")
                )
        );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", genderRadio);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", genderRadio);
    }

    @Step("Submit form")
    private void submitForm() {
        WebElement submitBtn = driver.findElement(By.id("submit"));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", submitBtn);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", submitBtn);
    }
}
