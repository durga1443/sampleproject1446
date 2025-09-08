package driversetup;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class codepractie {

	public static void main(String[] args) {
	  System.setProperty("webdriver.chrome.driver", "./Browserutils/chromedriver.exe");
		  
	  WebDriver driver =new ChromeDriver();
	  
	  driver.get("www.amazon.in");
           
	}

}
