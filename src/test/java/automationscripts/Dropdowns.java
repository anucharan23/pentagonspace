package automationscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdowns {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
		
        Thread.sleep(2000); 
       WebElement ele = driver.findElement(By.id("country"));
       Select s=new Select(ele);
       
//     s.selectByIndex(2);
//     s.selectByValue("germany");
       s.selectByVisibleText("Japan");
       Thread.sleep(3000);
//      s.deselectByVisibleText("Japan");
       driver.quit();
       
	}
}


