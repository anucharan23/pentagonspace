package automationscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Unhandledalertexception {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.hyrtutorials.com/p/alertsdemo.html");
		
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		driver.findElement(By.id("promptBox")).click();
		driver.close();
		
		/*
		 Exception Name: UnhandledAlertException
This exception happens when a JavaScript alert is open, but your code tries to do something else (like close the browser or click another element) without handling the alert first.
		 */
}
	
}
