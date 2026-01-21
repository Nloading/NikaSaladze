package org.nika.nikasalade;

import io.qameta.allure.Step;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AlertTests extends BaseTest {

    @Test
    public void alertWithTextboxTest() {
        driver.get("https://demo.automationtesting.in/Alerts.html");

        openTextboxAlert();
        sendKeysToAlert("Hello Nika");
        acceptAlert();

        WebElement result = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("demo1"))
        );

        Assert.assertTrue(result.getText().contains("Hello Nika"));
    }

    @Step("Open alert with textbox tab")
    private void openTextboxAlert() {
        WebElement textboxTab = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[contains(text(),'Alert with Textbox')]")
                )
        );
        textboxTab.click();
    }

    @Step("Send keys to alert: {text}")
    private void sendKeysToAlert(String text) {
        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(text(),'demonstrate the prompt box')]")
                )
        );
        button.click();

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(text);
    }

    @Step("Accept alert")
    private void acceptAlert() {
        Alert alert = driver.switchTo().alert();
        alert.accept();
    }
}
