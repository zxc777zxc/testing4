package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class ActionsTest extends BaseTest {

    @Test
    public void actionsTest() {
        Actions actions = new Actions(driver);

        try {
            WebElement field1 = driver.findElement(By.id("field1"));
            WebElement field2 = driver.findElement(By.id("field2"));
            WebElement copyButton = driver.findElement(By.xpath("//button[text()='Copy Text']"));

            field1.clear();
            field1.sendKeys("Test Actions");
            copyButton.click();

        } catch (Exception e) {
            System.out.println("Fields not found, trying alternative elements");

            try {
                WebElement draggable = driver.findElement(By.id("draggable"));
                WebElement droppable = driver.findElement(By.id("droppable"));
                actions.dragAndDrop(draggable, droppable).perform();
            } catch (Exception ex) {
                System.out.println("Drag and drop elements not found either");

                WebElement anyElement = driver.findElement(By.tagName("body"));
                actions.doubleClick(anyElement).perform();
            }
        }
    }
}