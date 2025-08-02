package automationscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignmentofdraganddrop {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/2018/09/automation-form.html");
        driver.manage().window().maximize();
        WebElement source = driver.findElement(By.id("draggable"));  //drag me to my target
        Thread.sleep(3000);
         WebElement target = driver.findElement(By.id("droppable")); //dropped       
        Actions act=new Actions(driver);
        act.dragAndDrop(source, target).build().perform();
        
	}

}
