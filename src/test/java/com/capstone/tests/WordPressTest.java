package com.capstone.tests;

import com.capstone.base.BaseTest;
import com.capstone.pages.HomePage;
import org.testng.annotations.Test;

public class WordPressTest extends BaseTest {
    @Test
    public void verifyCompleteFlow() {
        driver.get("https://wordpress.org/");
        HomePage home = new HomePage(driver);
        home.clickGetWordPress();

        home=new HomePage(driver)
        home.clickPhotoDirectoryFromCommunity();

        PhotoDirectoryPage photoPage = new PhotoDirectoryPage(driver);
        photoPage.searchPhoto("bird");

        Assert.assertTrue(photoPage.isPhotoDisplayed(), "Photos are not displayed!");
    }
}