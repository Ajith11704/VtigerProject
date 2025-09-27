package com.VTger.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	//decleration
	
	@FindBy(name="user_name")
	private WebElement untbx;
	
	@FindBy(name="user_password")
	private WebElement pwtbx;
	
	
	@FindBy(id="submitButton")
	private WebElement lgtbx;
	
	//initilization
	
	public LoginPage(WebDriver d) {
		PageFactory.initElements(d, this);
	}

	
	
	//utilization
	public WebElement getUntbx() {
		return untbx;
	}

	public WebElement getPwtbx() {
		return pwtbx;
	}

	public WebElement getLgtbx() {
		return lgtbx;
	}
	
	// bussiness logic
	public void login(WebDriver d,String username,String password) {
		LoginPage lp=new LoginPage(d);
		lp.getUntbx().sendKeys(username);
		lp.getPwtbx().sendKeys(password);
		lp.getLgtbx().click();
	}
	
	 
	 
	}
	

