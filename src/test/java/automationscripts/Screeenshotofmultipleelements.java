package automationscripts;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screeenshotofmultipleelements {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/");
        driver.manage().window().maximize();
        
        TakesScreenshot ts = (TakesScreenshot)driver;
        
       WebElement logo = driver.findElement(By.xpath("//body/div[@id='common-home']/div[@class='row']/div[@id='content']/div[@class='row']/div[1]"));
       File source1 = logo.getScreenshotAs(OutputType.FILE);
       File target1 = new File("C:\\Users\\hp\\eclipse-testing\\pentagonspace\\Screenshot\\mackbook.png");
           
       //For only Image of macbook
       
//     WebElement logo = driver.findElement(By.xpath("//img[@title='MacBook']"));
//     File source1 = logo.getScreenshotAs(OutputType.FILE);
//     File target1 = new File("C:\\Users\\hp\\eclipse-testing\\pentagonspace\\Screenshot\\mackbook11.png");

       
        source1.renameTo(target1);

        

	}

}
