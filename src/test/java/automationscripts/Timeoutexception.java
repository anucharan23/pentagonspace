package automationscripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Timeoutexception {

	public static void main(String[] args) {
		 
		WebDriver driver = new ChromeDriver();

					
		driver.manage().window().maximize();
					
		//driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(4));
					
		driver.get("https://omayo.blogspot.com/");
			/*
			Exception Name:TimeoutException
			This exception happens when a web page or action takes too long to load or complete, and the time limit set by Selenium is exceeded.
			*/
					
	}

}
