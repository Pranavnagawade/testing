package Selenium_p.Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class org {

	public static void main(String[] args) {

//		Open a https://demo.guru99.com/test/newtours/register.php	
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/newtours/register.php");
//			- Enter Contact Information details
//							- locate and enter value in first name text box
		driver.findElement(By.xpath("//input[@name='firstName']")).sendKeys("Pranav");
//							- locate and enter value in last name text box
		driver.findElement(By.xpath("//input[@name='lastNa me']")).sendKeys("Nagawade");
//							- locate and enter value in phone text box
		driver.findElement(By.xpath("//input[@name='phone']")).sendKeys("0000000");
//							- locate and enter value in email text box
		driver.findElement(By.xpath("//input[@name='userName']")).sendKeys("p@gmail.com");
//
//			- Enter Mailing Information
//							- locate and enter value in address text box
//							- locate and enter value in city text box
//							- locate and enter value in state text box
//							- locate and enter value in pincode text box
//
//			- Enter  User Information
//							- locate and enter value in username text box
//							- locate and enter value in password text box
//							- locate and enter value in confirm password text box
//
//							- locate and click on submit button


	}

}
