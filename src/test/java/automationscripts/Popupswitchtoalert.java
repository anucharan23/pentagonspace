package automationscripts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Popupswitchtoalert {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/alertsdemo.html");
        driver.manage().window().maximize();
        
       /* driver.findElement(By.xpath("//button[text()='Click me' and @id='alertBox']")).click();
       Alert al = driver.switchTo().alert();
       Thread.sleep(2000);
       al.accept();*/
        
       /*driver.findElement(By.id("confirmBox")).click();
        Alert al1 = driver.switchTo().alert();
        Thread.sleep(4000);
        al1.dismiss();*/
        
        driver.findElement(By.id("promptBox")).click();
        Alert al2 = driver.switchTo().alert();
        al2.sendKeys("Anusha");        
        al2.accept();

       WebElement la = driver.findElement(By.id("output"));
       System.out.println(la.getText());
              
	}

}
