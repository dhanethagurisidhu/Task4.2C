package sit707_week4;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class BunningsLoginTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.get("https://trade.bunnings.com.au/sign-in");
    }

    @After
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    private void enterLoginDetails(String usernameText, String passwordText) {
        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[type='text']"))
        );

        WebElement password = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[type='password']"))
        );

        username.clear();
        password.clear();

        if (usernameText != null) {
            username.sendKeys(usernameText);
        }

        if (passwordText != null) {
            password.sendKeys(passwordText);
        }
    }

    private void clickSignInButton() {
        WebElement signInButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(.,'Sign in') or contains(.,'Sign In')]")
                )
        );

        signInButton.click();
    }

    @Test
    public void testEmptyUsernameAndEmptyPassword() {
        enterLoginDetails("", "");
        clickSignInButton();

        Assert.assertTrue(driver.getCurrentUrl().contains("sign-in"));
    }

    @Test
    public void testInvalidUsernameAndEmptyPassword() {
        enterLoginDetails("wronguser", "");
        clickSignInButton();

        Assert.assertTrue(driver.getCurrentUrl().contains("sign-in"));
    }

    @Test
    public void testEmptyUsernameAndInvalidPassword() {
        enterLoginDetails("", "WrongPassword123!");
        clickSignInButton();

        Assert.assertTrue(driver.getCurrentUrl().contains("sign-in"));
    }

    @Test
    public void testInvalidUsernameAndInvalidPassword() {
        enterLoginDetails("wronguser", "WrongPassword123!");
        clickSignInButton();

        Assert.assertTrue(driver.getCurrentUrl().contains("sign-in"));
    }
}