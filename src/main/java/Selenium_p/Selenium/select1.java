package Selenium_p.Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class select1 {

	public static void main(String[] args) throws InterruptedException {
		// https://copyright.gov.in/UserRegistration/frmNewUser.aspx
		// - select India value from country dropdown

		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/automation-practice-form");
		//Thread.sleep(3000);
		
driver.findElement(By.xpath("//div[@class='css-19bb58m']")).click();
		
		Thread.sleep(3000);
		
		//locate all drop down values
		List<WebElement> listValues = driver.findElements(By.xpath("//div[@class='css-1nmdiq5-menu']/child::div/child::div"));
		
		
		//iterate all values
		for(WebElement abc : listValues)
		{
				
			String value = abc.getText();
			
			
			if(value.equals("Haryana"))
			{
				abc.click();
				
				break;
			}
			
			
		}
	}

}
