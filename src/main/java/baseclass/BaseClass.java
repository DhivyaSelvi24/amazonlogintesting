package baseclass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;


public class BaseClass {
public static WebDriver driver;

public static void browserLaunch(String browser) {
   if(browser.equalsIgnoreCase("chrome")) {
	   WebDriverManager.chromedriver().setup();
	   driver=new ChromeDriver();
   }
   else if(browser.equalsIgnoreCase("firefox")) {
	   WebDriverManager.firefoxdriver().setup();
	   driver=new FirefoxDriver();
   }
   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
   driver.manage().window().maximize();
}

public void click(WebElement click) {
	click.click();
}
//sendkeys
public static void sendKeys(WebElement element,String value) {
	
	element.sendKeys(value);

}

public static void URL(String url) {
	driver.get(url);
	
}

public boolean isDisplay(WebElement element) {
	return element.isDisplayed();
}

}