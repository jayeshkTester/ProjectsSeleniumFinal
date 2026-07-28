package SeleniumSeries2;

import io.qameta.allure.Description;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.Test;

public class Drivers {

    @Description("All Drivers")
    @Test
    public void Drivers() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver = new FirefoxDriver();
        driver = new EdgeDriver();
        driver = new SafariDriver();

        driver.manage().window().maximize();

        Thread.sleep(5000);
        driver.get("https://www.vwo.com/");

        System.out.println(driver.getTitle());
    }
}
