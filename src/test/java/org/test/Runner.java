package org.test;

import java.io.IOException;

import org.base.BaseClass;
import org.pojo.AdactingLoginPojo;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Runner extends BaseClass{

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
	
	@Test(dataProvider = "abidata")
	
	private void testcase1(String user, String pass) {
		AdactingLoginPojo ad = new AdactingLoginPojo();
        sendInput(ad.getTxtuser(),user );
		sendInput(ad.getTxtpass(),pass );
		click(ad.getLoginbutten());
		
	}
	
	 @DataProvider(name="abidata")
	 private String[][] inputdata() throws IOException {
		
		 return new String[][]
		 {{toreadexcel(1,1),toreadexcel(1,2)},{toreadexcel(2,3),
			 toreadexcel(2,1)},{toreadexcel(3,1),toreadexcel(3,3)}};
		 

	}

	
}

