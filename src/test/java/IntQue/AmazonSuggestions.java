package IntQue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;


// Write a small scenario using Selenium in Notepad that loads
// the Amazon application URL, enters "tablets" in the search box,
// and prints all the suggestions in the console.
public class AmazonSuggestions {

    public static void main(String[] args) throws InterruptedException{

        //Launch Browser
        WebDriver driver =new ChromeDriver();

        //Open Amazon Application
        driver.get("https://www.amazon.in");

        //Maximize Browser
        driver.manage().window().maximize();

        //Enter Tablet
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("tablets");

        //Wait for suggestions load
        Thread.sleep(3000);

        //Capture all suggestions count
        List<WebElement> suggestions = driver.findElements
                (By.xpath("//div[@class='two-pane-results-container']//div[contains(@class,'s-suggestion')]"));

        //Print suggestions count
        System.out.println("Total Suggestions: " + suggestions.size());

        //Print all suggestions
        for (WebElement suggestion : suggestions) {
            System.out.println(suggestion.getText());
        }

        //Close Browser
        driver.quit();
    }
}
