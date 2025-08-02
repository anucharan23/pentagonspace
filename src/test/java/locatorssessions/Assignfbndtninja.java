package locatorssessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignfbndtninja {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
		//facebook
		
//		driver.get("https://www.facebook.com/");
//		driver.manage().window().maximize();
//		driver.findElement(By.id("email")).sendKeys("abc123@gmail.com");
//		driver.findElement(By.name("pass")).sendKeys("123");
//		driver.findElement(By.name("login")).click();
		
		// tutorials ninja
		
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().window().maximize();
		driver.findElement(By.id("input-email")).sendKeys("cha123@gmail.com");
		driver.findElement(By.name("password")).sendKeys("12345");
//        driver.findElement(By.className("btn-primary")).click();
	}

}
