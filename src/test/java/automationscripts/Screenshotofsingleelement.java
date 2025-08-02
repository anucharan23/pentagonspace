package automationscripts;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screenshotofsingleelement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/");
        driver.manage().window().maximize();
        
        TakesScreenshot ts = (TakesScreenshot)driver;
        
        WebElement logo = driver.findElement(By.linkText("Qafox.com"));
        File source1 = logo.getScreenshotAs(OutputType.FILE);
        
        File target1 = new File("C:\\Users\\hp\\eclipse-testing\\pentagonspace\\Screenshot\\Logo.png");
        
        source1.renameTo(target1);

        

	}

}

