package automationscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Staleelementexception {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
				
				driver.get("https://omayo.blogspot.com/");
				driver.manage().window().maximize();
				
               Thread.sleep(2000);			
				WebElement ta = driver.findElement(By.id("ta1"));
				ta.sendKeys("kumar");
				Thread.sleep(2000);
				
				
				driver.findElement(By.linkText("compendiumdev")).click();
				
				driver.navigate().back();
				
				/*
				 Exception Name: StaleElementReferenceException
		This exception happens when you try to use a web element that is no longer attached to the current page DOM — for example, after the page reloads or navigates.
				 */
				
				
			}
		}
