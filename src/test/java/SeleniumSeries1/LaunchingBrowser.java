package SeleniumSeries1;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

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
