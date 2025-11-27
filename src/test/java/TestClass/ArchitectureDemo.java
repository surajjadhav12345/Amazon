package TestClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ArchitectureDemo {

    @Test
    public void verifySeleniumTitle() throws InterruptedException {
        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        // Open Selenium website
        driver.get("https://www.selenium.dev");

        // Maximize window
        driver.manage().window().maximize();
        Thread.sleep(3000);

        // Get and print title
        String actualTitle = driver.getTitle();
        System.out.println("Page Title: " + actualTitle);

        // Assert the title
        Assert.assertEquals(actualTitle, "Selenium", "Title mismatch!");

        // Close browser
        driver.quit();
    }
}