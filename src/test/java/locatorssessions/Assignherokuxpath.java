package locatorssessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignherokuxpath {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
		
	   driver.get("https://the-internet.herokuapp.com/login");	
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("abcde");
		Thread.sleep(2000); 
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("abc123");
//    	driver.findElement(By.xpath("//a[text()='Elemental Selenium']")).click();
		driver.findElement(By.xpath("//button[@type='submit']")).click();

		
//		DEMO GURU ASSIGNMENT

	    driver.get("https://demo.guru99.com/test/login.html");
//		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("abcde@gmail.com");
//    	Thread.sleep(2000); 
//		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("abc123");
//    	driver.findElement(By.xpath("//a[text()='Forgot your password?']")).click();
//   	driver.findElement(By.xpath("//button[@id='SubmitLogin']")).click();

	}

}
