package locatorssessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignlinkpartoiiallink {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		Thread.sleep(2000);  
		
//		GURU LOGIN
//      driver.get("https://demo.guru99.com/test/login.html#");
//		Thread.sleep(5000);
//	    driver.findElement(By.linkText("Forgot your password?")).click();
//	    driver.findElement(By.partialLinkText("Password")).click();
	
//    HEROKU LOGIN

	 driver.get("https://the-internet.herokuapp.com/login");
	 Thread.sleep(5000);
//    driver.findElement(By.linkText("Elemental Selenium")).click();
	driver.findElement(By.partialLinkText("Selenium")).click();
	
	
	}
}