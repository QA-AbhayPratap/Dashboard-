package dashboard.test.pages.login;

import org.openqa.selenium.By;
import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LogInPage {

    private final WebDriverWait wait;
    private WebDriver driver;

    private By passwordInput = By.xpath("//input[@id='formPassword']");
    private By loginButton = By.xpath("//button[@type='submit']");
    private By eyeIcon = By.className("passowrd-visible");
    private By errorMessage = By.className("invalid-credential-div");
    private By topLeftLogos = By.className("left-corner-login-image");
    private By janitriLogo = By.className("login-janitri-logo");
    private By subTitle = By.className("sub-title");
    private By userIdInput = By.id("formEmail");


    public LogInPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }


    public void enterUserId(String userId) {
        driver.findElement(userIdInput).sendKeys(userId);

        System.out.println("Userid filled");
    }

    public void enterPassword(String password) {
        driver.findElement(passwordInput).sendKeys(password);
        System.out.println("Password  is filled");

    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
        System.out.println("login button is clicked");
    }

    public boolean isPasswordMasked() {
        String type = driver.findElement(passwordInput).getAttribute("type");
        return type.equals("password");
    }

    public void togglePasswordVisibility() {
        driver.findElement(eyeIcon).click();

    }

    public boolean isLoginButtonEnabled() {
        return driver.findElement(loginButton).isEnabled();
    }

    public void refreshThePage() {
        driver.navigate().refresh();
    }

    public String validateURL() {

        String URL = driver.getCurrentUrl();
        System.out.println(URL);
        return URL;
    }

    public String getErrorMessage() {
        try {
            return driver.findElement(errorMessage).getText();
        } catch (Exception e) {
            return "No Error msg found";
        }
    }
    // top left corner both logo are presenr or not
    public boolean areLogosPresent(List<String> expectedAltTexts) {
        try {
            List<WebElement> logos = driver.findElements(topLeftLogos);

            for (String alt : expectedAltTexts) {
                boolean found = false;
                for (WebElement logo : logos) {
                    if (logo.getAttribute("alt").trim().equalsIgnoreCase(alt.trim())) {
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    System.out.println("Logo not found for alt text: " + alt);
                    return false;
                }
            }

            System.out.println("All expected logos are present.");
            return true;
        } catch (Exception e) {
            System.out.println("Exception while verifying logos: " + e.getMessage());
            return false;
        }
    }
    // Janitri logo validitation
    public boolean isJanitriLogoDisplayed() {
        try {
            return driver.findElement(janitriLogo).isDisplayed();
        } catch (Exception e) {
            System.out.println("Janitri logo not found: " + e.getMessage());
            return false;
        }
    }

    // tag line
    public String getSubTitleText() {
        try {
            return driver.findElement(subTitle).getText().trim();
        } catch (Exception e) {
            System.out.println("Subtitle not found: " + e.getMessage());
            return "";
        }
    }
    //user id

    public boolean isUserIdFieldReady() {
        try {
            WebElement userIdField = driver.findElement(userIdInput);
            return userIdField.isDisplayed() && userIdField.isEnabled();
        } catch (Exception e) {
            System.out.println("User ID field not found or not interactable: " + e.getMessage());
            return false;
        }
    }
    public boolean isUserPasswordFieldReady() {
        try {
            WebElement pwd = driver.findElement(loginButton);
            return pwd.isDisplayed() && pwd.isEnabled();
        }
        catch(Exception e){
            System.out.println("User pwd field not found or not interactable: " + e.getMessage());
            return false;
        }
    }
    // password eye button
    public boolean isPasswordToggleWorking() {
        try {
            WebElement passwordField = driver.findElement(passwordInput);
            WebElement eyeButton = driver.findElement(eyeIcon);
            // Step 1: Initially check if password is masked
            String initialType = passwordField.getAttribute("type Password");  // should be "password"

            // Step 2: Click eye icon
            eyeButton.click();
            Thread.sleep(500);  // small pause for DOM to update; use wait if needed

            // Step 3: Check if password is unmasked
            String toggledType = passwordField.getAttribute("type");  // should be "text"

            return initialType.equals("password") && toggledType.equals("text");

        } catch (Exception e) {
            System.out.println("Password toggle failed: " + e.getMessage());
            return false;
        }
    }
}

