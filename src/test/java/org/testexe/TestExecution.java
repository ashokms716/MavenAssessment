package org.testexe;

import java.time.Duration;

import org.helper.UtilityClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojoall.DashBoardPojo;
import org.pojoall.HomePagePojo;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TestExecution extends UtilityClass{

	
	
	@BeforeMethod
	private void bfMethodStartingLoginPage() {
		browserLaunch();
		loadUrl("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		maxBrowser();
		waitsImplict();
	}
	
	@Test(dataProvider = "TestDatas", priority = 1 , groups = "log")
	private void loginFunctionCheck(String userName , String password) {
		HomePagePojo h = new HomePagePojo();
	//using reusable methods and pojoclass locators 
		textFill(h.getUserBoxEle(), userName);
		textFill(h.getPassBoxEle(), password);
		
		buttonClick(h.getLogButtonEle());
		waitsImplict();
		//verify the dashboard after login Successful 
		waitsWebDriverwaitUrlContains("dashboard");
	    Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
		System.out.println("Verification Sucess ");		
	}
	
	
	@AfterMethod
	private void afMethodClosingLoginPage() {
		String ctl = driver.getCurrentUrl();
		
		if (ctl.contains("dash")) {
			System.out.println("Login Success");
		}
		
		else {
			System.out.println("Invalid Datas");
			driver.quit();
		}
	
	}

	@Test(priority = 2 , groups= "dashboard")
	private void dashBoardAdminDetailsCheck() {
		System.out.println("Test Case 2");
		DashBoardPojo d = new DashBoardPojo();
		HomePagePojo h = new HomePagePojo();
			loadUrl("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			textFill(h.getUserBoxEle(), "Admin");
			textFill(h.getPassBoxEle(), "admin123");
			buttonClick(h.getLogButtonEle());
		buttonClick(d.getMyInfoEle());
		buttonClick(d.getSaveEle());
		
		
	}
	
	
	
	@BeforeMethod
	private void bfMethodPimPage() {
		browserLaunch();
		loadUrl("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		maxBrowser();
		waitsImplict();
	}
	
	@Test(priority = 3 , groups = "dashboard2")
	private void pimpageVerify() {
		System.out.println("PIM Options Check ");
		HomePagePojo h = new HomePagePojo();
		DashBoardPojo d = new DashBoardPojo();
		textFill(h.getUserBoxEle(), "Admin");
		textFill(h.getPassBoxEle(), "admin123");
		buttonClick(h.getLogButtonEle());
		buttonClick(d.getPimMenuELe());
		buttonClick(d.getConfiqEle());
		WebElement opt = d.getOptElement();
		javaScriptClick(opt);
		System.out.println("Option Click");
			
		
		buttonClick(d.getContactEleClick());
		buttonClick(d.getSaveOptionEle());

	}
	
	
	
	
	
	
	
	@DataProvider(name= "TestDatas")
	private Object[][] testDatasLogin() {
		
		return new Object[][] {
			{"Admin" , "ADMIN@@112233"},
			{"AdminData", "admin@@123"},
			{"", "admin123"},
			{"",""},
			{"Admin", "admin123"}	
		};
	}
	
	
}
