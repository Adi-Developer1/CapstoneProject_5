package com.capstone.stepdef;

import com.capstone.base.BaseTest;
import com.capstone.pages.GetWordPressPage;
import com.capstone.pages.HomePage;
import com.capstone.pages.PhotoDirectoryPage;
import io.cucumber.java.en.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.time.Duration;

public class WordPressSteps extends BaseTest {

    HomePage home;
    GetWordPressPage getWP;
    PhotoDirectoryPage photoPage;
    WebDriverWait wait;

    public void initializeWait() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    @Given("Navigate To Home_Page")
    public void navigateToHomePage() {
        driver.get("https://wordpress.org/");
        initializeWait();
        home = new HomePage(driver);
    }

    @When("The Page is loaded")
    public void pageIsLoaded() {
        wait.until(ExpectedConditions.titleContains("WordPress"));
    }

    @Then("validate the title of Home_Page")
    public void validateHomePageTitle() {
        String expectedTitle = "WordPress.org";
        Assert.assertEquals(driver.getTitle(), expectedTitle, "Homepage title mismatch!");
    }

    @Then("Click on WordPress Option")
    public void clickWordPressOption() {
        home.clickGetWordPress();
        getWP = new GetWordPressPage(driver);
    }
    @Given("I am on Download page")
    public void iAmOnDownloadPage() {
        getWP = new GetWordPressPage(driver);
    }

    @Then("Verify the text {string} is displayed")
    public void verifyGetWordPressText(String expectedText) {
        wait.until(ExpectedConditions.visibilityOf(getWP.getHeaderElement()));
        Assert.assertEquals(getWP.getHeaderText(), expectedText, "Header text mismatch!");
    }

    @When("I click on Community and Photo Directory")
    public void clickCommunityAndPhotoDirectory() {
        home.clickPhotoDirectoryFromCommunity();
        photoPage = new PhotoDirectoryPage(driver);
    }

    @Then("I Should Navigate to photos page")
    public void navigateToPhotosPage() {
        wait.until(ExpectedConditions.urlContains("directory/photos"));
        Assert.assertTrue(driver.getCurrentUrl().contains("directory/photos"),
                "Not navigated to Photos page");
    }
    @Given("I am on Photos page")
    public void iAmOnPhotosPage() {
        photoPage = new PhotoDirectoryPage(driver);
    }

    @When("I search an item")
    public void searchAnItem() {
        photoPage.searchPhoto("Nature");
    }

    @Then("Verify the displayed photo")
    public void verifyDisplayedPhoto() {
        Assert.assertTrue(photoPage.isPhotoDisplayed(), "No images are displayed for search");
    }
}