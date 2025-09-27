package com.VTger.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.VTiger.GenericLibrary.SeleniumUtility;

public class HomePage {
	//decleration
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement imgAddress;
	
	
	@FindBy(linkText = "Sign Out")
	private WebElement signout;
	
	@FindBy(linkText = "Organizaions")
	private WebElement orgelement;
	
	@FindBy(linkText = "Contacts")
	private WebElement contactelement;
	
	@FindBy(linkText = "Opportunities")
	private WebElement opportunitieselement;
	
	
	
	public WebElement getOrgelement() {
		return orgelement;
	}

	public WebElement getContactelement() {
		return contactelement;
	}

	public WebElement getOpportunitieselement() {
		return opportunitieselement;
	}

	//intilization
	public HomePage(WebDriver d) {
		PageFactory.initElements(d, this);
		
		
	}

	public WebElement getImgAddress() {
		return imgAddress;
	}

	public WebElement getSignout() {
		return signout;
	}
	
	
	//bussiness logic
	
	public void logout(WebDriver d) {
		HomePage hp=new HomePage(d);
		WebElement element = hp.getImgAddress();
		SeleniumUtility s=new SeleniumUtility();
		s.mouseHover(d, element);
		hp.signout.click();
	}
	
	public void ClickOnOrganization(WebDriver d) {
		HomePage hp=new HomePage(d);
		hp.getOrgelement().click();
		
	}

}
