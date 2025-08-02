package automationscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Doubleclick {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.demo.guru99.com/test/simple_context_menu.html");
        driver.manage().window().maximize();
        
       WebElement db = driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
       Actions act1 = new Actions(driver);
       act1.doubleClick(db).build().perform();
	}
}
