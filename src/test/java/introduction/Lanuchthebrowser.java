package introduction;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Lanuchthebrowser {

	public static void main(String[] args) {
       WebDriver driver = new ChromeDriver();      //to launch chrome browser
       driver.get("https://www.facebook.com");     //to launch the application 
//       driver.get("https://www.instagram.com");
       
	}
	

}
