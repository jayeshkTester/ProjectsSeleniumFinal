package SeleniumSeries1;

import java.util.Scanner;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class UsingMultipleBrowser {

    public static void main(String[] args) throws InterruptedException {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the browser you want to launch (chrome/firefox/edge): ");
        String browser = scanner.nextLine().toLowerCase();

        WebDriver driver = null;

        switch (browser) {
            case "chrome":
                driver = new ChromeDriver();
                break;
            case "firefox":
                driver = new FirefoxDriver();
                break;
            case "edge":
                driver = new EdgeDriver();
                break;
            default:
                System.out.println("Invalid browser choice!");
                System.exit(0);
        }

        driver.get("https://www.google.com");
        Thread.sleep(10000);
        System.out.println("Browser launched successfully!");

        // Close the browser after use
        driver.quit();
    }
}