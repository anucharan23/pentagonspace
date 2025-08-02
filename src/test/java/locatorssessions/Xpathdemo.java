package locatorssessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpathdemo {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
//     	driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().window().maximize();
		
		Thread.sleep(2000); 
		//Xpath syntax 
		
		//tagname[@attribute='value']
		
		//tagname[text()='value']
//		
//		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys("abc@gmail.com");
//		Thread.sleep(2000); 
//		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("abc123");
//		driver.findElement(By.xpath("//a[text()='Forgotten Password']")).click();
	
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("abc@gmail.com");
		Thread.sleep(2000); 
		driver.findElement(By.xpath("//input[@name='pass']")).sendKeys("abc123");
		driver.findElement(By.xpath("//a[text()='Forgotten password?']")).click();
		
	}

}
