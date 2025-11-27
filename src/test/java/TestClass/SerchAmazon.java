package TestClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SerchAmazon {

	
		
		public static void main(String[] args) {
	        // Automatically setup ChromeDriver
	      WebDriverManager.chromedriver().setup();
	
	      // Launch Chrome browser
	        WebDriver driver = new ChromeDriver();
	
	        // Maximize the window
	        driver.manage().window().maximize();
	
	        // Navigate to Google
	        driver.get("https://www.amazon.in/");
	
	        // Locate the search box using name locator
        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));

        // Type a search query
	        searchBox.sendKeys("mause");
	
	        // Submit the search form
	        searchBox.submit();
	
	        // Wait for a few seconds to see results
	        try {
	            Thread.sleep(3000);
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }
	// Close the browser
	        driver.quit();
	    }

		// TODO Auto-generated method stub

	}


