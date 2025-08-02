package automationscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Draganddrop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://v1.training-support.net/selenium/drag-drop");
        driver.manage().window().maximize();
        WebElement source = driver.findElement(By.className("ui-draggable"));  //BALL
//        WebElement target = driver.findElement(By.id("droppable"));         //BOX1
        WebElement target1 = driver.findElement(By.id("dropzone2"));          //BOX2
        Actions act=new Actions(driver);
        act.dragAndDrop(source, target1).build().perform();
        

	}

}
