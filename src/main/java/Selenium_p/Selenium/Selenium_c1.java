package Selenium_p.Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_c1 {

	public static void main(String[] args) {
//		open https://www.saucedemo.com/ demo application in chrome browser
//			- Locate and enter value in username text box
//			- locate and enter value in password text box
//			- locate and click on login button
		
		WebDriver driver =new ChromeDriver(); 
		
		driver.get("https://www.saucedemo.com/");
		
		driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		
		
		

		

	}

}
