package SeleniumSeries8;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import java.util.Set;

public class Windows {

    EdgeDriver driver;

    @AfterTest
    public void OpenBrowser(){
        EdgeOptions edgeOptions = new EdgeOptions();
        edgeOptions.addArguments("--guest");
        driver = new EdgeDriver(edgeOptions);
    }

    @Description("Verify windows handle")
    @Test
    public void windows() throws InterruptedException{
        String URL = "https://the-internet.herokuapp.com/windows";
        driver.get(URL);
        driver.manage().window().maximize();

        String parentWindow = driver.getWindowHandle();

        driver.findElement(By.linkText("Click here")).click();

        Set<String> windowHandles = driver.getWindowHandles();
        System.out.println("Window Handles: " + windowHandles);

        for (String windowHandle : windowHandles) {
            driver.switchTo().window(windowHandle);
            if (driver.getPageSource().contains("New Window")) {
                System.out.println("Test Passed");
                break;
            }
        }

    }
    @AfterTest
    public void closeBrowser() {
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        driver.quit();
    }
}
