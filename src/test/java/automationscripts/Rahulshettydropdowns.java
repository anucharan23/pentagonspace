package automationscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Rahulshettydropdowns {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        WebElement ele = driver.findElement(By.id("dropdown-class-example"));
        Select s=new Select(ele);
        s.selectByIndex(1);
      s.selectByValue("option2");
      s.selectByVisibleText("Option3");
        Thread.sleep(3000);
      
        
//        System.out.println(driver.getTitle());
//        
//        System.out.println(driver.getCurrentUrl());
        
//        System.out.println(driver.getPageSource());
          driver.quit();
        
	}

}
