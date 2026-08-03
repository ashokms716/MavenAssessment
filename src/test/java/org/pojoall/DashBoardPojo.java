package org.pojoall;

import org.helper.UtilityClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashBoardPojo extends UtilityClass {

	
	public DashBoardPojo() {
		PageFactory.initElements(driver, this);
	}
	
	
	
	@FindBy(xpath = "//span[text()='My Info']")
	private WebElement myInfoEle;
	
	
	@FindBy(xpath = "(//button[text()=' Save '])[2]")
	private WebElement saveEle;
	
	
public WebElement getMyInfoEle() {
		return myInfoEle;
	}

	public WebElement getSaveEle() {
		return saveEle;
	}


	//pim option access WebElement 
	
	@FindBy(xpath = "//span[text()='PIM']")
	private WebElement pimMenuELe;
	
	@FindBy(xpath = "//span[text()='Configuration ']")
	private WebElement confiqEle;
	
	@FindBy(xpath = "//a[text()='Optional Fields']")
	private WebElement optElement;
	
	@FindBy(xpath = "(//span[@class='oxd-switch-input oxd-switch-input--active --label-right'])[1]")
	private WebElement contactEleClick;
	
	@FindBy(xpath = "//button[text()=' Save ']")
	private WebElement saveOptionEle;


	public WebElement getPimMenuELe() {
		return pimMenuELe;
	}

	public WebElement getConfiqEle() {
		return confiqEle;
	}

	public WebElement getOptElement() {
		return optElement;
	}

	public WebElement getContactEleClick() {
		return contactEleClick;
	}

	public WebElement getSaveOptionEle() {
		return saveOptionEle;
	}
	
	
	
}
