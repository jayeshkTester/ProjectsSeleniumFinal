package SeleniumSeries7;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ActionClass {

    EdgeDriver driver;

    @BeforeTest
    public void OpenBrowser() {
        EdgeOptions edgeOptions = new EdgeOptions();
        edgeOptions.addArguments("--guest");
        driver =new EdgeDriver(edgeOptions);
    }

    @Description("Action class")
    @Test
    public void test_action() throws InterruptedException {
        String url = "https://awesomeqa.com/practice.html";

        driver.get(url);
        driver.manage().window().maximize();

        WebElement firstname =driver.findElement(By.name("firstname"));

        Actions action = new Actions(driver);
        action.keyDown(Keys.SHIFT).sendKeys(firstname, "the testing academy").
                keyUp(Keys.SHIFT).build().perform();

    }

@AfterTest
    public void closeBrowser(){
    try{
            Thread.sleep(3000);

    }catch (InterruptedException e){
    throw new  RuntimeException(e);
    }
    driver.quit();
}



}
