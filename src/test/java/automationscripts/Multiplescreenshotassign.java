package automationscripts;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Multiplescreenshotassign {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        
        TakesScreenshot ts = (TakesScreenshot)driver;
        
       WebElement logo = driver.findElement(By.xpath("//div[@id='radio-btn-example']//fieldset"));
       File source1 = logo.getScreenshotAs(OutputType.FILE);
       File target1 = new File("C:\\Users\\hp\\eclipse-testing\\pentagonspace\\Screenshot\\radiobutton.png");
       source1.renameTo(target1);
	}

}
