package googleProject;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class SearchResult {

WebDriver driver;
Actions actions;
List<String>data=new ArrayList<>();
	


//  Method for Selecting specific search category and returns the text.

	public static String noOfResults(WebDriver driver,String text) {		
		driver.findElement(By.xpath("//div[@class='GG4mbd P3mIxe']//span[text()='"+text+"']")).click();
		driver.findElement(By.xpath("//div[@class='GG4mbd P3mIxe']//span[text()='Tools']/following-sibling::span")).click();
		WebElement result = driver.findElement(By.xpath("//*[@id='result-stats']"));
		return result.getText();
	}
	
	
//	Method for Capturing  ScreenShot
	
	public static String getScreenShot(WebDriver driver, String filename) {
		TakesScreenshot ts = (TakesScreenshot) driver;
        File sourcefile = ts.getScreenshotAs(OutputType.FILE);
        File targetfile = new File(System.getProperty("user.dir") + File.separator + "Screenshots" + File.separator + filename);      
        try {
            FileUtils.copyFile(sourcefile, targetfile);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
        return targetfile.getAbsolutePath();
	}
	
	
//	Method for Capturing Specific ScreenShot
	
	 public static String getWebElementScreenshot(WebElement element, String filename) {
	        File sourcefile = element.getScreenshotAs(OutputType.FILE);
	        File targetfile = new File(System.getProperty("user.dir") + File.separator + "Screenshots" + File.separator + filename);
	        try {
	            FileUtils.copyFile(sourcefile, targetfile);
	        } catch (IOException e) {
	            e.printStackTrace();
	            return null;
	        }
	        return targetfile.getAbsolutePath();
	    }

	

//	 Method for Driver initializing
	 
	@BeforeClass
	private void setUp() {
		driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15000));
		driver.manage().window().maximize();
	}
	
	
//	Fist Test for Finding Web Links and Print on console
	
	@Test(priority = 1)
	private void WebLink() {
		List<WebElement> Weblink = driver.findElements(By.xpath("//a[@href]"));        
        data.add("-------------Web Links-----------");
		for(WebElement link : Weblink) {
			if (!link.getText().isEmpty()) { 
				String text=link.getText();
                System.out.println(link.getText());

                data.add(text);
                 
            }
		}
			
	}
	
	
//	Second Test for Finding Search Options and Print on console
	
	@Test(priority = 2)
	private void Search() throws InterruptedException {
		actions = new Actions(driver);
		driver.navigate().refresh();
		driver.findElement(By.xpath("//*[@id='APjFqb']")).sendKeys("Cognizant");
		List<WebElement> List = driver.findElements(By.xpath("//ul[@role='listbox']//li"));
		int optSize = List.size();
		System.out.println("Options Count = " + optSize);
		Thread.sleep(2000);
		data.add("-------------Options-----------");
		for(WebElement list : List) {
						
			System.out.println(list.getText());
			
			data.add(list.getText());
			
		}
		
		
		 WebElement suggestionDiv = driver.findElement(By.xpath("//*[@id='Alh6id']/div[1]/div"));
		 getWebElementScreenshot(suggestionDiv, "options.png");
		
		actions.keyDown(Keys.ENTER).perform();
		
	}
	
	
//	Third Test for Clicking on All and Printing About result in console
	
	@Test(priority = 3)
	private void All() throws InterruptedException {
		Thread.sleep(5000);
		String result=noOfResults(driver,"All");
		System.out.println(result);
		getScreenShot(driver,"all.png");
		
		data.add("-------------About Results-----------");
		data.add(result);
		
	}

	
//	Fourth Test for Clicking on News and Printing About result in console
	
	@Test(priority = 4)
	private void News() throws InterruptedException {
		Thread.sleep(5000);
		String result= noOfResults(driver,"News");
		System.out.println(result);
		getScreenShot(driver,"news.png");
	    
	    data.add(result);
	
	}
	

//	Fifth Test for Clicking on Videos and Printing About result in console
	
	@Test(priority = 5)
	private void Videos() throws InterruptedException {
		Thread.sleep(5000);
		String result=noOfResults(driver,"Videos");
		System.out.println(result);
		getScreenShot(driver,"videos.png");

		data.add(result);
	
	}
	
	
//	Six Test for Clicking on Images and Printing About result in console
	
	@Test(priority = 6)
	private void Images() throws InterruptedException {
		Thread.sleep(5000);	
		driver.findElement(By.xpath("//div[@class='GG4mbd P3mIxe']//span[text()='Images']")).click();
		driver.findElement(By.xpath("//div[@class='GG4mbd']//span[text()='Tools']/following-sibling::span")).click();
		WebElement imageResult = driver.findElement(By.xpath("//*[@id='result-stats']"));
		String result=imageResult.getText();
		System.out.println(result);
		getScreenShot(driver,"images.png");
		
		data.add(result);

	}

	
//	Method for Quitting Browser
	
	@AfterClass
	private void exit() throws InterruptedException {
		Thread.sleep(2000);
		driver.quit();
		ExcelUtility.writeExcel(data);
	}
	
}
 