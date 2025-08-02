package automationscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mousehover {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.ebay.com/");
        driver.manage().window().maximize();
        
        WebElement hover = driver.findElement(By.linkText("Fashion"));//THIS IS FOR FASHION
        Actions act=new Actions(driver);
        act.moveToElement(hover).build().perform();
        Thread.sleep(2000);
        
       WebElement hover1 = driver.findElement(By.linkText("Electronics"));//THIS IS FOR ELECTRONICS
       Actions act1=new Actions(driver);
       act1.moveToElement(hover1).build().perform();
       Thread.sleep(2000);
        
        driver.quit();
        
	}

}
