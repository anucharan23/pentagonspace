import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Fbndtutorialsninjaassign2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
//		//facebook
//		driver.get("https://www.facebook.com/");
//		driver.manage().window().maximize();
//		driver.findElement(By.cssSelector("input#email")).sendKeys("abc123@gmail.com");
//		driver.findElement(By.cssSelector("input[name='pass']")).sendKeys("abc123");
//		driver.findElement(By.cssSelector("button[name='login']")).click();	
		
		
		//tutorials ninja
		
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().window().maximize();
		driver.findElement(By.cssSelector("input#input-email")).sendKeys("cha@gmail.com");
		driver.findElement(By.cssSelector("input[name='password']")).sendKeys("12345");
        driver.findElement(By.cssSelector("input[type='submit']")).click();
	}
}
