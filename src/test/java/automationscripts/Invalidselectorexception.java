package automationscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Invalidselectorexception {

		public static void main(String[] args) throws InterruptedException {
			
			WebDriver driver = new ChromeDriver();
				
				driver.get("https://www.demo.guru99.com/test/simple_context_menu.html");
				
				driver.manage().window().maximize();
				
				Thread.sleep(5000);
				
				WebElement doubleclick1 = driver.findElement(By.xpath("//button[@ondblclick='myFunction()'"));
				
				Actions act = new Actions(driver);
				
				act.doubleClick(doubleclick1).build().perform();
				
				/*
				 Exception Name: InvalidSelectorException
		This exception is thrown when a locator (such as an XPath or CSS selector) used to find an element is syntactically invalid or malformed. In the given code, the XPath expression is missing a closing square bracket ], causing Selenium to fail in parsing the selector correctly.
				 */
			}

	}

