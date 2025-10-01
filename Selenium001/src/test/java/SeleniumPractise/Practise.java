package SeleniumPractise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Practise {
	public static void main(String[] args) throws InterruptedException {
			WebDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			driver.get("https://www.pepperfry.com/?gad_source=1&gad_campaignid=20727947918&gbraid=0AAAAADxdgChlSiL0qJJrqoPTHaOVbuH_N&gclid=CjwKCAjwlaTGBhANEiwAoRgXBU36r0kNXfTBhFlcoLNTYkE67Bf_JRtsamzqN6xMJGcOF-CNkJPmPBoCABgQAvD_BwE");
			
			
			
			//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.navigate().refresh();
			
			//Thread.sleep(5000);
			driver.findElement(By.xpath("//pf-mobile-showcase//span[text()='Furniture']"));
			
			Actions act = new Actions(driver);
			
//		     act.moveToElement();
//			System.out.println(elm.getText());
			
			//driver.close();
			
			
	}

}
