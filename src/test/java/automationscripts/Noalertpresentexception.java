package automationscripts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Noalertpresentexception {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		 driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		 Alert alert = driver.switchTo().alert();
		 alert.accept();
		 driver.quit();
			
				        /*
				         Exception Name: NoAlertPresentException
		This exception is thrown when no alert is present on the page, but Selenium code tries to switch to or interact with one(or click operation not performed on the given element which will open the alert window).
				         */
			}

}
