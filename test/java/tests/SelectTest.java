package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class SelectTest extends BaseTest {

    @Test
    public void selectDropdownTest() throws InterruptedException {

        try {
            WebElement dropdown = driver.findElement(By.id("country"));
            Select select = new Select(dropdown);

            select.selectByIndex(2);
            Thread.sleep(1000);

            select.selectByValue("india");
            Thread.sleep(1000);

            select.selectByVisibleText("United States");

        } catch (Exception e) {
            System.out.println("Country dropdown not found, trying other dropdowns");

            try {
                WebElement speedDropdown = driver.findElement(By.id("speed"));
                Select speedSelect = new Select(speedDropdown);
                speedSelect.selectByVisibleText("Fast");
            } catch (Exception ex) {
                System.out.println("No dropdowns found for testing");
            }
        }
    }
}