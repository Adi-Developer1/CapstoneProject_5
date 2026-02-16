package com.capstone.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class GetWordPressPage {

    WebDriver driver;
    WebDriverWait wait;

    public GetWordPressPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @FindBy(xpath = "//h1[contains(text(),'Get WordPress')]")
    private WebElement headerText;
    public void waitForHeader() {
        wait.until(ExpectedConditions.visibilityOf(headerText));
    }

    public String getHeaderText() {
        waitForHeader();
        return headerText.getText().trim();
    }

    public boolean isHeaderDisplayed() {
        waitForHeader();
        return headerText.isDisplayed();
    }

    public WebElement getHeaderElement() {
        return headerText;
    }
}
