package automationscripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkboxes {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
		
        Thread.sleep(2000); 
        /*
        driver.findElement(By.id("sunday")).click();//click one check boxes
        Thread.sleep(2000);
        
        driver.findElement(By.id("monday")).click();
        Thread.sleep(2000);
        
        driver.findElement(By.id("tuesday")).click();
        Thread.sleep(2000);
        
        driver.findElement(By.id("wednesday")).click();
        Thread.sleep(2000);
        
        driver.findElement(By.id("thursday")).click();
        Thread.sleep(2000);
        
        driver.findElement(By.id("friday")).click();
        Thread.sleep(2000);
        
        driver.findElement(By.id("saturday")).click();
        Thread.sleep(2000);
        */
        
        List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@type='checkbox' and @class='form-check-input']"));
        
       /* System.out.println(checkboxes.size());
        
        for(int i=0;i<checkboxes.size();i++)//click all check boxes
        {
        	checkboxes.get(i).click();
        }
        
        Thread.sleep(5000);
        
        for(int i=0;i<checkboxes.size();i++)//unclick all checkboxes
        {
        	checkboxes.get(i).click();
        }
       
        Thread.sleep(2000);
        
        for(int i=0;i<4;i++)//click first four
        {
        	checkboxes.get(i).click();
        }
        
        Thread.sleep(2000);*/
      
        for(int i=4;i<checkboxes.size();i++)//click last three
        {
        	checkboxes.get(i).click();
        }
        
        Thread.sleep(2000);
        driver.quit();
        
	}

}
