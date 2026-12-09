package com.bua.automation;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BrowserNavigation {

    static final String FIRST_SITE  = "https://www.wikipedia.org/";
    static final String SECOND_SITE = "https://www.python.org/";
    static final int WAIT_MS = 3000;

    public static void main(String[] args) throws InterruptedException {

        ChromeOptions options = new ChromeOptions();
        options.setBinary("C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe");
        WebDriver driver = new ChromeDriver(options);

        try {
            driver.manage().window().maximize();

            driver.navigate().to(FIRST_SITE);
            printPage(driver, "1. navigate().to(first site)");
            saveScreenshot(driver, "1_first_site");
            Thread.sleep(WAIT_MS);

            driver.navigate().to(SECOND_SITE);
            printPage(driver, "2. navigate().to(second site)");
            saveScreenshot(driver, "2_second_site");
            Thread.sleep(WAIT_MS);

            driver.navigate().back();
            printPage(driver, "3. navigate().back()");
            saveScreenshot(driver, "3_back");
            Thread.sleep(WAIT_MS);

            driver.navigate().forward();
            printPage(driver, "4. navigate().forward()");
            saveScreenshot(driver, "4_forward");
            Thread.sleep(WAIT_MS);

            driver.navigate().refresh();
            printPage(driver, "5. navigate().refresh()");
            saveScreenshot(driver, "5_refresh");
            Thread.sleep(WAIT_MS);

        } finally {
            driver.quit();
            System.out.println("Browser closed with driver.quit()");
        }
    }

    static void printPage(WebDriver driver, String step) {
        System.out.println("Step: " + step);
        System.out.println("   Page title : " + driver.getTitle());
        System.out.println("   Current URL: " + driver.getCurrentUrl());
        System.out.println("--------------------------------------------");
    }

    static void saveScreenshot(WebDriver driver, String name) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Path dest = Path.of("screenshots", name + ".png");
            Files.createDirectories(dest.getParent());
            Files.copy(src.toPath(), dest, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            System.out.println("Could not save screenshot: " + e.getMessage());
        }
    }
}
