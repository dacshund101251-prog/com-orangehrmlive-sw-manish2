package testsuite;

import browserfactory.BaseTest;
import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;

    public class ForgotPasswordTest extends BaseTest {

        @Test
        public void userShouldNavigateToForgotPasswordPageSuccessfully() {

            // Click "Forgot your password?"
            driver.findElement(By.xpath("//p[@class='oxd-text oxd-text--p orangehrm-login-forgot-header']")).click();

            // Verify Reset Password text
            String actualText = driver.findElement(By.xpath("//h6[text()='Reset Password']")).getText();
            Assert.assertEquals(actualText, "Reset Password", "Reset Password text not displayed");

            // Click Cancel button
            driver.findElement(By.xpath("//button[text()=' Cancel ']")).click();

            // Verify Login text
            String loginText = driver.findElement(By.xpath("//h5[text()='Login']")).getText();
            Assert.assertEquals(loginText, "Login", "Login page not displayed");
        }
    }





