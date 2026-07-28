package SeleniumSeries1;

import io.qameta.allure.Description;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Launch {

    @Description("Launch browser")
    @Test
    public void launchBrowser() {

        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.vwo.com/");
        System.out.println(driver.getTitle());


        driver.quit();
    }
}
