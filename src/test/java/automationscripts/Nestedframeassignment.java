package automationscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Nestedframeassignment {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Frames.html");
        driver.manage().window().maximize();

        driver.findElement(By.linkText("Iframe with in an Iframe")).click();
        
       WebElement frame1 = driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']")); 
       driver.switchTo().frame(frame1);
       
      WebElement frame2 = driver.findElement(By.xpath("//iframe[@src='SingleFrame.html']"));
       driver.switchTo().frame(frame2);
      
       driver.findElement(By.xpath("//input[@type='text']")).sendKeys("anusha");       
       driver.switchTo().defaultContent();
        Thread.sleep(2000);
        
       driver.findElement(By.partialLinkText("Home")).click();
        
        
    
    
	}
}
