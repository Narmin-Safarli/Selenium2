package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class GecikenElement {
    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://anarabbas.com/labs/auto-lab");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            WebElement delayButton = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.id("delayBtn"))
            );

            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", delayButton);

            wait.until(ExpectedConditions.elementToBeClickable(delayButton));


            long startTime = System.currentTimeMillis();
            js.executeScript("arguments[0].click();", delayButton);

            WebElement delayedElement = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("dynReveal"))
            );

            long endTime = System.currentTimeMillis();
            long elapsedMs = endTime - startTime;

            System.out.println("Element " + elapsedMs + " ms sonra göründü.");
            System.out.println("Elementin mətni: " + delayedElement.getText());

        } finally {
            driver.quit();
        }
    }
}