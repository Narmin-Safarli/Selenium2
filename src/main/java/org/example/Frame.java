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

public class Frame {
    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        try {
            driver.get("https://anarabbas.com/labs/auto-lab");

            // ====== 1) Xarici frame-ə switch et (#demoFrame) ======
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("demoFrame")));

            // ====== 2) Frame daxilindəki mətn sahəsinə yaz ======
            WebElement frameInput = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("frameInput"))
            );
            frameInput.sendKeys("Narmin");

            // ====== 3) Frame daxilindəki düyməyə klik et ======
            WebElement frameBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("frameBtn"))
            );
            js.executeScript("arguments[0].click();", frameBtn);

            // ====== 4) İkinci (nested) frame-ə switch et (#innerFrame) ======
            // Diqqət: hazırda 1-ci frame-in içindəyik, nested frame də onun daxilindədir.
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("innerFrame")));

            // ====== 5) Nested frame daxilindəki düyməyə klik et ======
            WebElement innerFrameBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("innerFrameBtn"))
            );
            js.executeScript("arguments[0].click();", innerFrameBtn);

            // ====== 6) Əsas səhifəyə qayıt ======
            driver.switchTo().defaultContent();

            // ====== 7) Əsas səhifədə bir elementi tapıb mətnini çap et ======
            // Qeyd: əsas səhifədəki hər hansı sabit elementi seçə bilərsiniz.
            WebElement mainPageElement = driver.findElement(By.tagName("body"));
            System.out.println("Əsas səhifəyə uğurla qayıtdıq.");
            System.out.println("Səhifə title: " + driver.getTitle());

        } finally {
            driver.quit();
        }
    }
}