package automationscripts;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Rahulshettyswitchwindow {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        
        driver.findElement(By.linkText("Open Tab")).click();
		
		 Set<String> allids = driver.getWindowHandles();
		
         List<String> ids = new ArrayList(allids);
		 
		 String parentwindow=ids.get(0);
		 String childwindow = ids.get(1);
		 driver.switchTo().window(childwindow);
		 
		 driver.findElement(By.linkText("Access all our Courses")).click();
		
		 String title = driver.getTitle();
		 System.out.println(title);
		 
//		 driver.switchTo().window(parentwindow);
//		 String title1 = driver.getTitle();
//		 System.out.println(title1);
		 

	}
}
