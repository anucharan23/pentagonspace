package locatorssessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Linktextdemo {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
//		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().window().maximize();
		
		Thread.sleep(2000);   // driver will wait for  2 seconds to perform any action
		
//		driver.findElement(By.linkText("Forgotten Password")).click();
//		driver.findElement(By.partialLinkText("Password")).click();
		
		
		driver.get("https://www.facebook.com/");
//		driver.findElement(By.linkText("Forgotten password?")).click();
		driver.findElement(By.partialLinkText("Forgotten")).click();	
	}
}
