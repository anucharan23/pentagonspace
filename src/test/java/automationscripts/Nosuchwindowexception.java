package automationscripts;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Nosuchwindowexception {

	public static void main(String[] args) {
		
		       WebDriver driver = new ChromeDriver();
		        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		        driver.manage().window().maximize();
		        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		        driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		        Set<String> windowIDs = driver.getWindowHandles();
		        List<String> windowid = new ArrayList(windowIDs);
		        String parentid = windowid.get(0);
		        String childid = windowid.get(1);
		        driver.switchTo().window(childid);
		        String title = driver.getTitle();
		        System.out.println("The title of the page is: " + title);
		       driver.close(); // Closes the child window
		        //  Now try switching to the closed child window → triggers NoSuchWindowException
		       driver.switchTo().window(childid); // <-- This line throws NoSuchWindowException
		        // Optional: do any action to show the error
		       System.out.println(driver.getTitle());
		      
		       /*
		        Exception Name: NoSuchWindowException
	This exception is thrown when Selenium tries to switch to a browser window or tab that has already been closed or does not exist.
		    Give close replace quit it shows no such session exception    */
		    }
}
