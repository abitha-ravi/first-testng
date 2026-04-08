package org.test;

import java.io.IOException;
import org.base.BaseClass;

import org.openqa.selenium.WebElement;
import org.pojo.AdactingLoginPojo;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class A extends BaseClass{
	
	@BeforeClass
	  public static void beforeRunAllTest() {
	    launchbrowser();
	    maximizeWindow();
	}
	
	 
	 @AfterClass
	 public static void afterRunAllTest() {
		driver.quit();
}
	
	@BeforeMethod
	public  void RunBeforeEachTest() {
	    openUrl("https://adactinhotelapp.com/");

	}
	
	@AfterMethod
	public  void RunAfterEachTest() throws InterruptedException {
		Thread.sleep(3000);

	}

	@Test
			
		public void Testcase1() throws IOException {
    	
		 AdactingLoginPojo ad = new AdactingLoginPojo();
			sendInput(ad.getTxtuser(),toreadexcel(1,1));
			sendInput(ad.getTxtpass(),toreadexcel(1,2));
			click(ad.getLoginbutten());
		    WebElement x= findByXpath("//input[@value='Hello Abitharavi!']");
		    String value = x.getAttribute("value");
		      System.out.println(value);
		   Assert.assertTrue(value.equals("Hello Abitharavi!"));

	}

	@Test
	private void testc2() {
		System.out.println("abi2");

	}

	@Test
	
	private void testc3() {
		System.out.println("abi3");

	}

	@Test
		
	private void testc4() {
		System.out.println("abi4");

	}
	
	
	
	
	
	
	
	
	
	
	
}
