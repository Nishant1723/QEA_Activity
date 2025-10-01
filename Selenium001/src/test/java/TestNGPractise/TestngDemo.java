package TestNGPractise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestngDemo {
	
	WebDriver driver;
	
	@Test
	private void test() {
		System.out.println("Test Passed");
		
		driver.findElement(By.id("start-date")).sendKeys("17-10-2003");
    	driver.findElement(By.id("end-date")).sendKeys("12-8-2025");

	}
	@Test
	private void test1() {
		System.out.println("Test Passed1");
		
		
	}
	
	@BeforeMethod
	private void beforetest() {
		System.out.println(" BeforeTest Passed");
		driver = new ChromeDriver(); 	
        driver.get("https://testautomationpractice.blogspot.com/");

	}
	@AfterMethod
	private void aftertest() {
		System.out.println(" After Test Passed");
		driver.quit();

	}

}
