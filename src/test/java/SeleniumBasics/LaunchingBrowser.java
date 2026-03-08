package SeleniumBasics;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.swing.*;
import java.time.Duration;

public class LaunchingBrowser {

    public static void main(String[] args) throws InterruptedException {

        // Launch ChromeDriver
        WebDriver driver = new ChromeDriver();

        // Wait for 5 sec
        Thread.sleep(5000);

        // Open VWO Url
        String URL = "https://www.vwo.com/";
        driver.get(URL);

        // Maximize Window
        driver.manage().window().maximize();


    }
}
