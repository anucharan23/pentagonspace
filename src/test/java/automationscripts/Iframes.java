package automationscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iframes {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://v1.training-support.net/selenium/iframes/");
        driver.manage().window().maximize();
//       WebElement frame1 = driver.findElement(By.xpath("//iframe[@src='/selenium/frame1']"));
//        driver.switchTo().frame(frame1);//by using webelement
          driver.switchTo().frame(0);//.frame(0) index
          WebElement cl = driver.findElement(By.id("actionButton"));
          cl.click();

        driver.switchTo().defaultContent();
        
        Thread.sleep(3000);

//        WebElement frame2 = driver.findElement(By.xpath("//iframe[@src='/selenium/frame2']"));
//        driver.switchTo().frame(frame2);//.frame(1) index
        driver.switchTo().frame(1);
        WebElement cl1 = driver.findElement(By.id("actionButton"));
        cl1.click();
       
	}

}
