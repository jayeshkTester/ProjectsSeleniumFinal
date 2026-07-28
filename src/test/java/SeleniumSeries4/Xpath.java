package SeleniumSeries4;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Xpath {

    @Description("Verify the locators working all ok")
    @Test
    public void verifyLocators() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://app.vwo.com/#/login");
        driver.manage().window().maximize();

        //Find input box for username
        WebElement emailInputBox = driver.findElement(By.xpath("//input[@placeholder='Enter email ID']"));
        emailInputBox.sendKeys("jk71197@gmail.com");

        Thread.sleep(5000);

        //Find username box for Password
        WebElement passwordInputBox = driver.findElement(By.xpath("//input[@placeholder='Enter password']"));
        passwordInputBox.sendKeys("Jay@8230");

        //Click on login button
        WebElement submitButton = driver.findElement(By.xpath("//button[@type='submit']"));
        submitButton.click();

        //wait for the error
        Thread.sleep(5000);

        //Verify the error
        WebElement error = driver.findElement(By.xpath("//div[@class='notification-box-description']"));
        Assert.assertEquals(error.getText(), "Your email, password, IP address or location did not match");

        Thread.sleep(5000);
        driver.quit();

    }
}
