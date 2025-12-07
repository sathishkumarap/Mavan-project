package org.test;


import java.time.Duration;
import java.util.Set;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class BaseClass {

	public static WebDriver driver;
	public static WebDriver chromeBrowser() {
		 driver = new ChromeDriver();
		 return driver;
	}
	
	//browser methods
	public static void urlLaunch(String url ) {
		driver.get(url);
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(sec));

	}
	
	public static String getTitle() {

		String title = driver.getTitle();
		System.out.println(title);
		return title;

	}
	public static String currentUrl() {
		
		String currentUrl = driver.getCurrentUrl();
		System.out.println(currentUrl);
		return currentUrl;
	}
	
     public static void quit() {
		driver.quit();
	}
	
    public static void close() {
	         driver.close();
}
    
	//webelement methods

    public static void sendKeys() {
		sendKeys();
	}
    
	public static void sendKeys(WebElement element, String value) {
		element.sendKeys(value);
	}
	
	public static void click(WebElement element) {
		element.click();
	}
	
	public static void clear(WebElement element) {
		element.clear();
	}
	
	public static String getText(WebElement element) {
		String text = element.getText();
		System.out.println(text);
		return text;
	}
	
	public static void displayed(WebElement element) {
		element.isDisplayed();
	}
	
	public static void enable(WebElement element) {
		element.isEnabled();
	}
	public static void selected(WebElement element) {
		element.isSelected();

	}
	
//navigation method
	
	public static void  refresh() {
		driver.navigate().refresh();
	}

	public static void forward() {
		driver.navigate().forward();
	}
	public static void back() {
		driver.navigate().back();
	}

	public static void navigate(String url) {
		driver.navigate().to(url);
	}

	//actions method
	
	public static void moveto(WebElement element,WebElement value) {
		Actions a = new Actions(driver);
		a.moveToElement(element).moveToElement(element).click().perform();	
	}
	public static void dragndrop(WebElement src,WebElement des) {
		Actions a = new Actions(driver);
		a.dragAndDrop(src, des).perform();
	}
	
	//select method
	
	public static void byIndex(WebElement element,int index) {
		Select s = new Select(element);
		s.selectByIndex(index);
	}
	public static void byValue(WebElement element,String value) {
		Select s = new Select(element);
        s.selectByValue(value);
	}
	public static void byVtext(WebElement element,String value) {
		Select s= new Select(element);
		s.selectByVisibleText(value);
		
	}
	public static void getOptions() {
	
	}
	public static void getallselect() {
		
	}
	
    public static void getfrstselect() {
	
    }
    
    //alert method
    
    public static void accept() {
		driver.switchTo().alert().accept();
	}
    
    public static void dismiss() {
		driver.switchTo().alert().dismiss();
	}
    
    //getwindow
    
    public static String windowHandle() {
		String windowHandle = driver.getWindowHandle();
		System.out.println(windowHandle);
		return windowHandle;
	}
    public static 	Set<String> windowHandles() {
		Set<String> windowHandles = driver.getWindowHandles();
		System.out.println(windowHandles);
		return windowHandles;
	}
    //frame
    
    public static void frameindex(int i) {
	driver.switchTo().frame(i);
    }
    
    public static void frameName(String name) {
		driver.switchTo().frame(name);
	}
    public static void frameElement(WebElement element) {
		driver.switchTo().frame(element);
	}
    
    public static void defaultcontent() {
		driver.switchTo().defaultContent();
	}
    
   
	}
	
	
	
	
	
	
	
	
	

