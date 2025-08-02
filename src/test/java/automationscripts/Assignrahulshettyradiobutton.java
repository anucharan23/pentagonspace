package automationscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignrahulshettyradiobutton {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
       
       WebElement radio = driver.findElement(By.xpath("//input[@value='radio1']"));
        radio.click();
       
        System.out.println(radio.isSelected());
        
        Thread.sleep(2000);
        
        System.out.println(radio.isEnabled());

        driver.quit();
        

	}

}

