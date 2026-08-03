package org.pojoall;

import org.helper.UtilityClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePagePojo extends UtilityClass {

	public HomePagePojo() {
		PageFactory.initElements(driver, this);
	}
	
		
			
	@FindBy(name = "username")
	private WebElement userBoxEle;
	
	@FindBy(name = "password")
	private WebElement passBoxEle;
	
	
	@FindBy(xpath = "//button[text()=' Login ']")
	private WebElement logButtonEle;

	
	@FindBy(xpath = "//p[text()='Invalid credentials']")
	private WebElement msgValueEle;
	
	

	

	public WebElement getMsgValueEle() {
		return msgValueEle;
	}


	public WebElement getUserBoxEle() {
		return userBoxEle;
	}


	public WebElement getPassBoxEle() {
		return passBoxEle;
	}


	public WebElement getLogButtonEle() {
		return logButtonEle;
	}
	
	
	
	
	
}
