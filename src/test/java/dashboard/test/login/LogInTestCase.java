
package dashboard.test.login;

import dashboard.test.base.BaseTest;
import dashboard.test.pages.login.LogInPage;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class LogInTestCase extends BaseTest {

    @Test(priority = 1)
    public void verifyDashboardLogosLeftCorner() {
        LogInPage loginPage = new LogInPage(driver);

        List<String> expectedLogos = Arrays.asList("CDSCO", "ISO");
        boolean allPresent = loginPage.areLogosPresent(expectedLogos);

        Assert.assertTrue(allPresent, "One or more logos are missing on the dashboard.");
    }

    @Test(priority = 2)
    public void verifyJanitriLogoIsDisplayed() {
        LogInPage loginPage = new LogInPage(driver);
        Assert.assertTrue(loginPage.isJanitriLogoDisplayed(), "Janitri logo is not displayed on the dashboard.");
    }

    @Test(priority = 3)
    public void verifyTaglineText() {
        LogInPage loginPage = new LogInPage(driver);

        String expectedTagline = "Your Pregnancy and Newborn Monitoring Partner";
        String actualTagline = loginPage.getSubTitleText();

        Assert.assertEquals(actualTagline, expectedTagline, "Tagline text does not match!");
    }
    @Test(priority = 4)
    public void verifyUserIdFieldIsPresentAndClickable() {
        LogInPage loginPage = new LogInPage(driver);
        Assert.assertTrue(loginPage.isUserIdFieldReady(), "User ID input field is not present or not clickable.");
    }
    @Test(priority = 5)
    public void verifyUserPasswordFieldIsPresentAndClickable() {
        LogInPage loginPage = new LogInPage(driver);
        Assert.assertTrue(loginPage.isUserPasswordFieldReady(), "User password input field is not present or not clickable.");
    }

    @Test(priority = 6)
    public void testPasswordMaskingToggle() throws InterruptedException {
        LogInPage loginPage = new LogInPage(driver);
        loginPage.enterPassword("Test123");
        Assert.assertTrue(loginPage.isPasswordMasked(), "Password should be masked by default");

        loginPage.togglePasswordVisibility();
        Thread.sleep(1000); // wait for the toggle UI change

        Assert.assertFalse(loginPage.isPasswordMasked(), "Password should be unmasked after toggling");
    }

    @Test(priority = 7)
    public void testLoginButtonEnableWhenFieldsAreEmpty() {
        LogInPage loginPage = new LogInPage(driver);
        System.out.println("Login button state: " + loginPage.isLoginButtonEnabled());
        Assert.assertTrue(loginPage.isLoginButtonEnabled(), "Login button should be disabled when fields are empty");
        loginPage.validateURL();
    }

    @Test(priority = 8)
    public void testInvalidLoginErrorMessage() throws InterruptedException {
        LogInPage loginPage = new LogInPage(driver);
        Thread.sleep(1000);
        loginPage.clickLogin();
        loginPage.refreshThePage();
        loginPage.enterPassword("invalidpass");
        Thread.sleep(4000);
        loginPage.clickLogin();
        String error = loginPage.getErrorMessage();
        System.out.println("Error Message: " + error);
    }
}