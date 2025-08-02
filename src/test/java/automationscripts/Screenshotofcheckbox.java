package automationscripts;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screenshotofcheckbox {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
         TakesScreenshot ts = (TakesScreenshot)driver;
         
//         WebElement checkbox = driver.findElement(By.xpath("//label[normalize-space()='Option1']"));
//         File source1 = checkbox.getScreenshotAs(OutputType.FILE);
//         File target1 = new File("C:\\Users\\hp\\eclipse-testing\\pentagonspace\\Screenshot\\checkbox.png");
//         
         WebElement logo = driver.findElement(By.xpath("//img[@class='logoClass']")); 
         File source1 = logo.getScreenshotAs(OutputType.FILE);
          File target1 = new File("C:\\Users\\hp\\eclipse-testing\\pentagonspace\\Screenshot\\logorahul.png");
         
         source1.renameTo(target1);
	}

}
