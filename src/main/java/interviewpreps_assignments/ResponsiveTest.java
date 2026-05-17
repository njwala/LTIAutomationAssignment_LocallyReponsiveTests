package interviewpreps_assignments;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ResponsiveTest {
	
	
	WebDriver driver;
	private HashMap<String, Dimension> deviceMap=new  HashMap<String, Dimension>(){
		{
		put("iPad Pro" ,new Dimension(1024,1266));
		put("Samsung Galaxy s8+" ,new Dimension(360,740));
		put("Nest Hub Max" ,new Dimension(1280,800));
	}
		};
	
		
		WebDriverWait wait=null;
	
	@BeforeMethod(description="to launch the browser")
	public void setUp() {
		
		driver=new ChromeDriver();
		driver.get("C:\\Users\\ASUS\\eclipse-workspace\\LTIAssignment\\src\\main\\java\\interviewpreps_assignments\\responsive.html");
		wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		
		
	}
	
	@Test(description="checking the web page is responsive or not")
	public void responsiveTest() {
		for(Map.Entry<String, Dimension> device:deviceMap.entrySet()) {
			System.out.println(device.getKey() + ":" +device.getValue());
			//Dimension dimension=new Dimension(501,741);
			if(device.getKey().equalsIgnoreCase("iPad Pro")) {
			   driver.manage().window().setSize(device.getValue());
			   System.out.println("running tests on iPad Pro");
			}
			else if(device.getKey().equalsIgnoreCase("Samsung Galaxy s8+")) {
				 driver.manage().window().setSize(device.getValue());
				   System.out.println("running tests on" + device.getKey());
				   WebElement button=driver.findElement(By.id(""));
				   Assert.assertEquals(button.isDisplayed(), true);
			}
			else if(device.getKey().equalsIgnoreCase("Nest Hub Max")) {
				 driver.manage().window().setSize(device.getValue());
				   System.out.println("running tests on" + device.getKey());
				
			
		}
	}

  }
}
