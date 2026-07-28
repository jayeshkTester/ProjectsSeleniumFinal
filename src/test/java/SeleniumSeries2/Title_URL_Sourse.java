package SeleniumSeries2;

import io.qameta.allure.Description;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Title_URL_Sourse {

    @Description("To get title, URL & source detail")
    @Test

    public void detail (){
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.vwo.com/");

        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getPageSource()); 
    }
}
