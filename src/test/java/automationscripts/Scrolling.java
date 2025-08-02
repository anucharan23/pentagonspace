package automationscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;

public class Scrolling {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        
        JavascriptExecutor js = (JavascriptExecutor) driver;
        
      //1)scrolling by pixel-
        
//        js.executeScript("window.scrollBy(0,1000)", "");
        
        
        //2)scrolling till end of the page and top of the page-
        
//        js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
//        Thread.sleep(2000);
//        js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
        
        
        //3)scrolling till the web element-
        
//       WebElement mac = driver.findElement(By.linkText("MacBook"));
        
         WebElement mac = driver.findElement(By.xpath("//img[@title='MacBook']"));
         js.executeScript("arguments[0].scrollIntoView();",mac);

        
	}

}
