package Selenium_p.Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class frame {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		WebDriver driver=  new ChromeDriver();
		driver.get(" https://prafpawar11.github.io/mainFrame.html");
		driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Pranav");
		
		//Frame name 
		//frame webelement
		//frame index
		//frame id 
		
		driver.switchTo().frame("mainframe");
		
		driver.findElement(By.xpath("//input[@id='TestNG']")).click();
		Thread.sleep(1000);
		
		driver.switchTo().parentFrame();
		
		WebElement element = driver.findElement(By.xpath("//iframe[@src='/subFrame.html']"));
		
		driver.switchTo().frame(element);
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//input[@id='POM']")).click();
		
		
		driver.switchTo().defaultContent();
		System.out.println(driver.getTitle());
	
		
		
		
	}

}
