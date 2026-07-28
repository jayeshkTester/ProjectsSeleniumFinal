package SeleniumSerles5;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Webtable {

    @Description("We are working on webtable project")
    @Test
    public void webtableProject() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://awesomeqa.com/webtable.html");
        driver.manage().window().maximize();

        String firstPart = "//table[@id='customers']/tbody/tr[";
        String secondPart = "]/td[";
                String thirdPart= "]";

        int row= driver.findElements(By.xpath("//table[@id='customers']/tbody/tr")).size();
        int col= driver.findElements(By.xpath("//table[@id='customers']/tbody/tr[2]/td")).size();

        for(int i=2; i<=row; i++){
            for (int j=1; j<=col; j++){
                String dynamic_path= firstPart+i+secondPart+j+thirdPart;
                String data = driver.findElement(By.xpath(dynamic_path)).getText();

                if(data.contains("Helen Bennett")){
                    String country_path = dynamic_path+"/following-sibling::td";
                    String country_text = driver.findElement(By.xpath(country_path)).getText();
                    System.out.println("------");
                    System.out.println("Helen Bennett is In - " + country_text);

                }
            }
        }

        Thread.sleep(5000);
        driver.quit();

    }




}
