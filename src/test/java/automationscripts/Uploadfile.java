package automationscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Uploadfile {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.id("filesToUpload")).sendKeys("C:\\python.png");
		
		if(driver.findElement(By.id("fileList")).getText().equals("python.png"))
		{
			System.out.print("File is Uploaded");
		}
		else {
			System.out.print("File is Not Uploaded");

		}
			
			
		}
		
	}
	



