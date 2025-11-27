package TestClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class GoogleSearch {
	public static void main(String[] args) {
        // Automatically setup ChromeDriver
        WebDriverManager.chromedriver().setup();
// Launch Chrome browser
        WebDriver driver = new ChromeDriver();
// Maximize the window
        driver.manage().window().maximize();
// Navigate to Google
        driver.get("https://www.google.com");
// Locate the search box using name locator
        WebElement searchBox = driver.findElement(By.name("q"));
// Type a search query
        searchBox.sendKeys("Selenium WebDriver");
// Submit the search form
        searchBox.sendKeys(Keys.ENTER);

// Wait for a few seconds to see results
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
// Close the browser
        driver.quit();
    }


}
