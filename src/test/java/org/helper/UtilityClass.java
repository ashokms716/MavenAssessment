package org.helper;


import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UtilityClass {

	

public static WebDriver driver;
public static JavascriptExecutor js ;
public static WebDriverWait wait ;
public static Select s ;


	
	public static  void browserLaunch() {
		 driver = new ChromeDriver();
	}
	
	
	
	public static  void refreshPage() {
		
		driver.navigate().refresh();
	}
	
	
	
	public static void maxBrowser() {
	driver.manage().window().maximize();

	}
	
	
	
	public static  String titleFetch() {
	
		String t = driver.getTitle();
		return t;
	}
	
	
	public static void closeBrowser() {
	driver.close();

	}
	
	//get method alternate 
	public static void loadUrl(String urlValue) {
		driver.get(urlValue);
	}
	
	//sendkeys alternate 
	public static void textFill(WebElement ele ,String textValue ) {
	ele.sendKeys(textValue);

	}
	
	public static void javaScriptClick(WebElement ele) {
		 js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()", ele);
		

	}
	
	public static  void waitsWebDriverwait() {
		
		 wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	public static  void waitsWebDriverwaitUrlContains(String url) {
		
		 wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 wait.until(ExpectedConditions.urlContains(url));

	}
	
	public static void javaScriptSendKeys(String textValue , WebElement ele) {
		 js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].setAttribute('value','"+textValue+"')", ele);
		

	}
	
	public static void buttonClick(WebElement ele  ) {
		ele.click();

		}
public static String  currentUrlFetch() {
	String url = driver.getCurrentUrl();
	return url;
}
	
	//attribute
	public static  String attributeGet(WebElement ele) {
		
		String a1 = ele.getAttribute("value");
		return a1;
	}
	
	
	public static  void selectClassByValue(WebElement ele, String eleValue ) {
		s = new Select(ele);
		s.selectByValue(eleValue);

	}
	
	
	public static  void waitsImplict() {
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}
	


}
