package MakeMyTrip;
import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import javax.swing.*;
import java.time.Duration;

public class MakeMyTripProject {


        ChromeDriver driver;

        @BeforeTest
        public void openBrowser(){
            ChromeOptions chromeOptions = new ChromeOptions();
            chromeOptions.addArguments("--guest");
            driver = new ChromeDriver(chromeOptions);
        }

        @Description("Verify Actions")
        @Test
        public void test_actions() throws InterruptedException {
            String URL = "https://www.makemytrip.com/";
            driver.get(URL);
            driver.manage().window().maximize();

            //Wait for popup
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@data-cy='closeModel']")));

            //Dismiss popup
            driver.findElement(By.xpath("//span[@data-cy='closeModel']")).click();


            // Select From City

            WebElement fromCity = driver.findElement(By.id("fromCity"));
            Actions actions = new Actions(driver);
            actions.moveToElement(fromCity).click().sendKeys("Del").build().perform();

            Thread.sleep(5000);

            actions.moveToElement(fromCity).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();

            // Select To City

            WebElement toCity = driver.findElement(By.id("toCity"));
            Actions action = new Actions(driver);
            action.moveToElement(fromCity).click().sendKeys("Mumbai").build().perform();

            Thread.sleep(5000);

            actions.moveToElement(fromCity).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();


        }
    @AfterTest
    public void closeBrowser () {
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        driver.quit();
    }
}
