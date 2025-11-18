package testsuite;

import browserfactory.BaseTest;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;


    public class LoginTest extends BaseTest {

        String baseUrl = "https://opensource-demo.orangehrmlive.com/";

        @Before
        public void setUp() {
            openBrowser(baseUrl);
        }
        @Test
        public void userShouldLoginSuccessfullyWithValidCredentials() {
            WebElement adminField = driver.findElement(By.name("username"));
            adminField.sendKeys("Admin");
            WebElement passwordField = driver.findElement(By.name("password"));
            passwordField.sendKeys("admin123");
            // Find log in button element and click on it
            WebElement loginBtn = driver.findElement(By.xpath("//button[@type='submit']"));
            loginBtn.click();
            String expectedText = "Dashboard";
            WebElement actualTextElement = driver.findElement(By.xpath("//h6"));
            Assert.assertEquals("not found a page", expectedText, actualTextElement.getText());
        }

       @After
        public void tearDown() {
//        closeBrowser();
        }
    }


