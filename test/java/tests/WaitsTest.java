package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.*;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.NoSuchElementException;

public class WaitsTest extends BaseTest {

    @Test
    public void explicitWaitTest() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement nameField = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("name"))
        );
        nameField.sendKeys("Test Explicit Wait");

        try {
            WebElement alertButton = driver.findElement(By.xpath("//button[contains(text(),'Alert')]"));
            alertButton.click();
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
        } catch (Exception e) {
            System.out.println("Alert button not found, continuing with other tests");
        }
    }

    @Test
    public void fluentWaitTest() {
        Wait<WebDriver> fluentWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(15))
                .pollingEvery(Duration.ofSeconds(2))
                .ignoring(NoSuchElementException.class);

        WebElement element = fluentWait.until(driver ->
                driver.findElement(By.id("email"))
        );

        element.sendKeys("test@example.com");
    }
}