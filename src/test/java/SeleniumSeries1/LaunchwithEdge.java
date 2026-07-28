package SeleniumSeries1;

import io.qameta.allure.Description;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class LaunchwithEdge {

    @Description("Launch with Edge Driver")
    @Test
    public void LaunchWithEdgeDriver(){

        EdgeDriver driver = new EdgeDriver();
        driver.get("https://www.vwo.com/");
        driver.manage().window().maximize(); //To manage driver to maximize window
        System.out.println(driver.getTitle());


        driver.close();
    }
}
