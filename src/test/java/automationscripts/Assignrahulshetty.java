package automationscripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignrahulshetty {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        
       /*
        * driver.findElement(By.id("checkBoxOption1")).click();
       Thread.sleep(2000);
       driver.findElement(By.id("checkBoxOption2")).click();
       Thread.sleep(2000);
       driver.findElement(By.id("checkBoxOption3")).click();
       Thread.sleep(2000);*/
      List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@type='checkbox']"));
       
      System.out.println(checkboxes.size());
        
       /* for(int i=0;i<3;i++)//click all check boxes
        {
        	checkboxes.get(i).click();
        }
        
        Thread.sleep(2000);
        
        for(int i=0;i<3;i++)//unclick all check boxes
        {
        	checkboxes.get(i).click();
        }
        
        Thread.sleep(2000);
        
        for(int i=0;i<2;i++)//click first two checkboxes
        {
        	checkboxes.get(i).click();
        }*/
        
        for(int i=1;i<checkboxes.size();i++)//click last two
        {
        	checkboxes.get(i).click();
        }
        
        Thread.sleep(2000);
        
        driver.quit();
       
        
	}

}
