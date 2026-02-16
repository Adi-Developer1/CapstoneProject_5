package com.capstone.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PhotoDirectoryPage {

    WebDriver driver;
    WebDriverWait wait;

    public PhotoDirectoryPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void searchPhoto(String keyword) {
        wait.until(ExceptionConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Search photos']")))
                .sendKeys(keyword+Keys.ENTER);
    }
    public boolean isPhotoDisplayed() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("img")));
        return driver.findElements(By.tagName("img")).size() > 0;
    }
}