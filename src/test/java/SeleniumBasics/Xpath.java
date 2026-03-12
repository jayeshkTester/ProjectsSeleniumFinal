package SeleniumBasics;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Xpath {


    ChromeDriver driver;

    @BeforeTest
    public void openBrowsers(){

        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--guest");
        driver = new ChromeDriver(chromeOptions);
    }

    @Description("Xpath checks")
    @Test
    public void checkXpaths() throws InterruptedException {
        String driverURL =  "https://app.vwo.com/#/login";
        driver.get(driverURL);
        driver.manage().window().maximize();

        WebElement logIn_userName = driver.findElement(By.id("login-username"));
        logIn_userName.sendKeys("jk71197@gmai.com");
        Thread.sleep(5000);

        WebElement logIn_passWord = driver.findElement(By.id("login-password"));
        logIn_passWord.sendKeys("Jay@8230");
        Thread.sleep(5000);

        WebElement logIn_btn = driver.findElement(By.id("js-login-btn"));
        logIn_btn.click();
        Thread.sleep(5000);

        WebElement error_check = driver.findElement(By.xpath("//*[text()='Your email, password, IP address or location did not match']"));
        Assert.assertEquals(error_check.getText(), "Your email, password, IP address or location did not match");



    }
}
