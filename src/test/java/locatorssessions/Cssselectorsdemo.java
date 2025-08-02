package locatorssessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Cssselectorsdemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/login");
		driver.manage().window().maximize();
		
		Thread.sleep(5000);
		
		driver.findElement(By.cssSelector("input#username")).sendKeys("abc");
		driver.findElement(By.cssSelector("input[type='password']")).sendKeys("abc123");
		driver.findElement(By.cssSelector("button.radius")).click();
	}

}
