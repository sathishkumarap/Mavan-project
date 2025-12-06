package org.main;



import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Baseclass {
	public static WebDriver driver;
	public static WebDriver chromeBrowser() {
		WebDriverManager.chromedriver().setup();
		 return driver=new ChromeDriver();
	}
	public static WebDriver edgeBrowser() {
		WebDriverManager.edgedriver().setup();
		 return driver=new EdgeDriver();
	}
	public static WebDriver firefoxBrowser() {
		WebDriverManager.firefoxdriver().setup();
		 return driver=new FirefoxDriver();
	}
//	Browser (WebDriver) methods
	public static void urlLaunch(String url) {
		driver.get(url);
		driver.manage().window().maximize();
	}
	public static  String getTitle() {
	    String text = driver.getTitle();
		return text;			
	}
	public static String getCurrentUrl() {
		String text=driver.getCurrentUrl();
		return text;
	}
	public static String getPageSource() {
		String text=driver.getPageSource();
		return text;
	}
	public static void implicitWait(int sec) {
		driver.manage().timeouts().implicitlyWait(sec, TimeUnit.SECONDS);
	}
	public static void close() {
		driver.close();
	}
	public static void quit() {
		driver.quit();
	}
//	WebElement Methods
	
	public static void click(WebElement element) {
	element.click();	
	}
	public static void sendkeys(WebElement element,String keys) {
		element.sendKeys(keys);
	}
	public static String  getText(WebElement element) {
		 return element.getText();
	}
	public static String getAttribute (WebElement element, String value) {
		return element.getAttribute(value);
	}
	public static boolean isDisplayed(WebElement element) {
		return element.isDisplayed();
	}
	public static boolean isEnabledd(WebElement element) {
		return element.isEnabled();
	}
	public static boolean isSelected(WebElement element) {
		return element.isSelected();
	}
	public static void clear(WebElement element) {
		element.clear();	
	}
//	 Navigation methods
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
