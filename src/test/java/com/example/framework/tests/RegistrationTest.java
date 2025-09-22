
package com.example.framework.tests;

import com.example.framework.base.BaseTest;
import com.example.framework.pages.HomePage;
import com.example.framework.pages.RegistrationPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegistrationTest extends BaseTest {

    @Test
    public void successfulRegistrationTest() {
        HomePage homePage = new HomePage(driver);
        homePage.navigateTo("https://rahulshettyacademy.com/client");

        RegistrationPage registrationPage = homePage.goToRegistrationPage();
        registrationPage.register("John", "Doe", "john.doe@example.com", "1234567890", "Password123");

        // Add a proper assertion here, e.g., by checking for a success message or the URL.
        // For now, we'll just assert that the title is not the same as the registration page title.
        Assert.assertNotEquals(driver.getTitle(), "Register");
    }
}
