package automationscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ebayscrollassign {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.ebay.com/");
        driver.manage().window().maximize();
        
        Thread.sleep(2000);
        
        JavascriptExecutor js = (JavascriptExecutor) driver;
        
         //1)scrolling by pixel-
        
//        js.executeScript("window.scrollBy(0,2500)", "");
        
        //2)scrolling till end of the page and top of the page-
        
//      js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
//      Thread.sleep(2000);
//      js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
      
         //3)scrolling till the web element-
      
//    WebElement ele = driver.findElement(By.xpath("//h3[normalize-space()='New Electronics']"));
//    js.executeScript("arguments[0].scrollIntoView();",ele);
      
      WebElement dis = driver.findElement(By.xpath("//h2[normalize-space()='Discover rare finds']")); 
      js.executeScript("arguments[0].scrollIntoView();",dis);
      
	}

}
