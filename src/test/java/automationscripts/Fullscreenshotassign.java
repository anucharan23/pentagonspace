package automationscripts;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Fullscreenshotassign {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
         TakesScreenshot ts = (TakesScreenshot)driver;
        
        File source = ts.getScreenshotAs(OutputType.FILE);
        File target = new File("C:\\Users\\hp\\eclipse-testing\\pentagonspace\\Screenshot\\rahulshetty.png");
        
        source.renameTo(target);
	}

}
