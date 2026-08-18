package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AlertsAndModal {
    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        try {
            driver.get("https://anarabbas.com/labs/auto-lab");


            WebElement alertBtn = driver.findElement(By.id("alertBtn"));
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", alertBtn);
            wait.until(ExpectedConditions.elementToBeClickable(alertBtn));
            js.executeScript("arguments[0].click();", alertBtn);

            Alert simpleAlert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Simple Alert mətni: " + simpleAlert.getText());
            simpleAlert.accept(); // qəbul et


            WebElement confirmBtn = driver.findElement(By.id("confirmBtn"));
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", confirmBtn);
            wait.until(ExpectedConditions.elementToBeClickable(confirmBtn));
            js.executeScript("arguments[0].click();", confirmBtn);

            Alert confirmAlert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Confirm mətni: " + confirmAlert.getText());
            confirmAlert.dismiss(); // imtina et


            WebElement promptBtn = driver.findElement(By.id("promptBtn"));
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", promptBtn);
            wait.until(ExpectedConditions.elementToBeClickable(promptBtn));
            js.executeScript("arguments[0].click();", promptBtn);

            Alert promptAlert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Prompt mətni: " + promptAlert.getText());
            promptAlert.sendKeys("Narmin"); // öz adınızı yazın
            promptAlert.accept();

            WebElement openModalBtn = driver.findElement(By.id("openModal"));
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", openModalBtn);
            wait.until(ExpectedConditions.elementToBeClickable(openModalBtn));
            js.executeScript("arguments[0].click();", openModalBtn);


            WebElement modalInput = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("modalInput"))
            );
            modalInput.sendKeys("Narmin");

            WebElement modalSubmitBtn = driver.findElement(By.id("modalSubmit"));
            js.executeScript("arguments[0].click();", modalSubmitBtn);

            System.out.println("Saxta modal uğurla tamamlandı (findElement ilə, switchTo().alert() işlədilmədi).");

        } finally {
            driver.quit();
        }
    }
}