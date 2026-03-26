package Selenium_p.Selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class alt {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
//		https://demoqa.com/alerts
//			- open application, 
//			- locate and click on 1st click me button,
//			- switch focus to alert pop up
//			- capture alert pop up text
//			- click ok button

		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/alerts");
		driver.findElement(By.xpath("//button[@id='promtButton']")).click();
		
		Alert alt =driver.switchTo().alert();
		Thread.sleep(2000);
		alt.sendKeys("pranav");
		alt.accept();
		
		//driver.close();
		
		
		
		

	}

}
