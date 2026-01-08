package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import java.util.List;

public class PageCheckTest extends BaseTest {

    @Test
    public void checkPageElements() {
        System.out.println("=== Checking page elements ===");

        String[] commonIds = {"name", "email", "phone", "textarea", "country", "datepicker"};

        for (String id : commonIds) {
            List<WebElement> elements = driver.findElements(By.id(id));
            if (!elements.isEmpty()) {
                System.out.println("✓ Found element with id: " + id);
            } else {
                System.out.println("✗ Element with id '" + id + "' not found");
            }
        }

        System.out.println("\n=== Checking buttons ===");
        List<WebElement> buttons = driver.findElements(By.tagName("button"));
        System.out.println("Found " + buttons.size() + " buttons");

        for (WebElement button : buttons) {
            System.out.println("Button text: '" + button.getText() + "'");
        }

        System.out.println("\n=== Checking links ===");
        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println("Found " + links.size() + " links");

        System.out.println("\nPage title: " + driver.getTitle());
        System.out.println("Current URL: " + driver.getCurrentUrl());
    }
}