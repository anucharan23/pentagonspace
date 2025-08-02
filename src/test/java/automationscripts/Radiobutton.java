package automationscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radiobutton {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        
        WebElement radio = driver.findElement(By.id("male"));
         radio.click();
        
        System.out.println(radio.isSelected());
        
        
        System.out.println(radio.isEnabled());
        Thread.sleep(2000);
		
        
        driver.quit();
	}

}
