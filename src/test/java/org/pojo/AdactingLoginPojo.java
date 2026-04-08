package org.pojo;

import org.base.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdactingLoginPojo extends BaseClass {

	public AdactingLoginPojo() {
		
		PageFactory.initElements(driver, this);
	}
	
	@FindAll({
		
		@FindBy(id="username"),
		@FindBy(xpath="//input[contains(@name,'user')]"),
		@FindBy(xpath="//input[@type='text']")
				
	})
	private WebElement txtuser;
	
	@CacheLookup
	@FindBy(name = "password")
	private WebElement txtpass;
	
	@CacheLookup
	@FindBy(xpath = "//input[@type='Submit']")
	private WebElement loginbutten;

	public WebElement getTxtuser() {
		return txtuser;
	}

	public WebElement getTxtpass() {
		return txtpass;
	}

	public WebElement getLoginbutten() {
		return loginbutten;
	}

	
	
	
	
	
	
	
	
}
