package autotest.tests;

import autotest.pages.LoginPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasicTest{

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void setUpTest() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void happyFlowBuy() throws InterruptedException {

        String url = "https://www.saucedemo.com/";
        driver.get(url);

        WebElement loginPage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");

        driver.findElement(By.id("login-button")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("add-to-cart-sauce-labs-backpack"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#shopping_cart_container > a > span"))).isDisplayed();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("shopping_cart_container"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("item_4_title_link"))).isDisplayed();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkout"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("first-name"))).sendKeys("rob");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("last-name"))).sendKeys("ai");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("postal-code"))).sendKeys("1111");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("continue"))).click();


        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("finish"))).click();

        Boolean doesExist = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#checkout_complete_container > h2"))).isDisplayed();

        Assertions.assertTrue(doesExist);
    }


}

