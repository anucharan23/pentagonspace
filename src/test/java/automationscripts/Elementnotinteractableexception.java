package automationscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Elementnotinteractableexception {
	
	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.className("gsc-input")).sendKeys("kumar");
		
	//	driver.findElement(By.id("hbutton")).sendKeys("kumar");
		/*
		 Exception Name: ElementNotInteractableException
This exception occurs when Selenium tries to interact with an element that is present in the DOM but not currently visible or cannot be interacted with (e.g., hidden, disabled, or off-screen).
		 */
	}
}
