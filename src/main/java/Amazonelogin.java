import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

public class Amazonelogin {
	
	
	
	    public static void main(String[] args) {

	       
	        WebDriver driver = new ChromeDriver();

	        // Open website (use your test website!)
	        
	        driver.get("https://www.opencart.com/");

	        driver.manage().window().maximize();
	        
	        driver.findElement(By.xpath("//a[@class='btn btn-black navbar-btn']")).click();
	        
	      
	     
	    }

		
	}



