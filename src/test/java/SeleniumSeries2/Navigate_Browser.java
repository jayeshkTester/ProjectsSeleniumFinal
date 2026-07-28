package SeleniumSeries2;

import io.qameta.allure.Description;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Navigate_Browser {

    @Description("Navigate browser")
    @Test
    public void Navigate_Browser(){

        WebDriver driver = new ChromeDriver();
        driver.navigate().to("https://www.vwo.com/");
        driver.navigate().back();
        driver.navigate().refresh();
    }
}
