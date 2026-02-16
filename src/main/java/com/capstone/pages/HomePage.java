package com.capstone.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;
    Actions actions;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        actions = new Actions(driver);
    }

    public void clickGetWordPress() {
        WebElement getWordPressBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[contains(text(), 'Get WordPress')]")
                )
        );
        getWordPressBtn.click();
    }

    public void clickPhotoDirectoryFromCommunity() {
        WebElement community = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[contains(text(), 'Community')]")
                )
        );

        actions.moveToElement(community).perform();

        WebElement photoDirectory = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//span[contains(text(), 'Photo Directory')]")
                )
        );
        photoDirectory.click();
    }
}