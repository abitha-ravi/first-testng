package org.test;

import org.base.BaseClass;
import org.openqa.selenium.WebElement;
import org.pojo.AdactingLoginPojo;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Abi extends BaseClass{

	@BeforeClass
	private void beforrunclass() {
		launchbrowser();
		maximizeWindow();

	}
	
	@AfterClass
	private void afterrunclass() {
		quitBrowser();
	}
	
	@BeforeMethod
	private void beforerunmethod() {
		openUrl("https://adactinhotelapp.com/");
	}
	
	@AfterMethod
	private void afterrunmethod() throws InterruptedException {
		Thread.sleep(3000);

	}
	@Parameters({"username","password"})
	@Test
	private void Testcase1(String user,String pass) {
	
		AdactingLoginPojo ad = new AdactingLoginPojo();
		sendInput(ad.getTxtuser(),user);
		sendInput(ad.getTxtpass(),pass);
		click(ad.getLoginbutten());
	    WebElement x= findByXpath("//input[@value='Hello Abitharavi!']");
	    String value = x.getAttribute("value");
	      System.out.println(value);
	   Assert.assertTrue(value.equals("Hello Abitharavi!"));
		
		
		
	}
	
	
	
	
	
	
	
	
}
