package Activity;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Activity5 {
	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver(); 
		

		 
//	 	Getting Web Link
	
        driver.get("https://testautomationpractice.blogspot.com/");
        
//        Manage the window by maximizing
              
        driver.manage().window().maximize();
        
//    -------------	Performing Operations on Date Picker ------------------
        
        
//				------------- Date Type 1 -------------
        
        String exp = "2023";
        String mon = "August";
        String actDate = "12";
        
//        System.out.println(mon + " " + exp);
        
       driver.findElement(By.xpath("//input[@id='datepicker']")).click();
                
//       System.out.println(expText);
        
        WebElement ye = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']"));
        int year =Integer.parseInt(ye.getText());
               
        if (year < Integer.parseInt(exp)) {
        	
        //	forward
        	
        	while(true) {
        		String expText = driver.findElement(By.xpath("//div[@class='ui-datepicker-title']")).getText();
        		if(expText.equals(mon + " " + exp)) {
        			break;
        		} else {
        			
        			WebElement forw = driver.findElement(By.xpath("//a[@data-handler='next']"));
                	forw.click();       
        		}
        		        				
        	}      	
        	
        } else if(year  > Integer.parseInt(exp)) {
        	
        	//backward
        	
        	while(true) {
        		String expText = driver.findElement(By.xpath("//div[@class='ui-datepicker-title']")).getText();
        		if(expText.equals(mon + " " + exp)) {
        			break;
        		}
        		
        		WebElement prev = driver.findElement(By.xpath("//a[@data-handler='prev']"));
            	prev.click();      		
        	}          	
        	
        }
        
        List<WebElement> weE = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//td//a"));
      
        	for(WebElement w : weE) {
        		if(w.getText().equals(actDate)) {
        			w.click();
      	}
        
       
//        			------------- Date Type 2 -------------
        
//        String year = "2025";
//        String month = "Aug";
//        String date = "12";
//        
////      Year  
//        
//        driver.findElement(By.xpath("//input[@id='txtDate']")).click();
//        
//        WebElement yea = driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
//        
//        Select sel = new Select(yea);
//        
//        sel.selectByVisibleText(year);
//        
////        Month
//             
//        Select sel2 =  new Select(driver.findElement(By.xpath("//select[@class='ui-datepicker-month']")));
//        
//        sel2.selectByVisibleText(month);
//        
////        Date
//        
//        List<WebElement> weE = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//td//a"));
//        
//        for(WebElement w : weE) {
//        	if(w.getText().equals(date)) {
//        		w.click();
//        	}
//        }
//        
//        
////					------------- Date Type 3 -------------
//               
//    	driver.findElement(By.id("start-date")).sendKeys("17-10-2003");
//    	
//    	driver.findElement(By.id("end-date")).sendKeys("12-8-2025");
        
        }

	}
}

