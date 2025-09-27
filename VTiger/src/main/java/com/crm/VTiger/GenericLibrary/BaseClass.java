package com.crm.VTiger.GenericLibrary;

import java.io.IOException;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.VTger.ObjectRepository.HomePage;
import com.VTger.ObjectRepository.LoginPage;

public class BaseClass {
	public static WebDriver d;
	public FileUtility f=new FileUtility();
	public SeleniumUtility sutil=new SeleniumUtility();
	
	@BeforeSuite
	public void DataBaseConnection() {
		Reporter.log("database connected successfully",true);
	}
	@BeforeTest
	public void LaunchBrowser() throws IOException {
		d=new ChromeDriver();
		 sutil.maximizeBrowser(d);
		 sutil.implicitwait(d);
		String URL=f.readDataFromProperty("url");
		sutil.navigateToUrl(d, URL);
//		d.get(URL);
		Reporter.log("browser launched successfully,true");
	}
	@BeforeMethod
	public void LoginToVtiger() throws IOException {
		LoginPage lp=new LoginPage(d);
		String un = f.readDataFromProperty("username");
		String pw = f.readDataFromProperty("password");
		lp.login(d, un, pw);
		Reporter.log("login in successfully",true);
		
	}
	@AfterMethod
	public void LogOutFromVtiger() {
		HomePage hp=new HomePage(d);
		hp.logout(d);
//		WebElement element=hp.getImgAddress();
//		Actions a=new Actions(d);
//		a.moveToElement(element).perform();
//		hp.getSignout().click();
		Reporter.log("logout success",true);
		
	}
	@AfterTest
	public void closeBrowser() {
		sutil.CloseTheBrowser(d);
		Reporter.log("browser closed success",true);
		
	}
	
	@AfterSuite
	public void databasedisconnection() {
		Reporter.log("database disconnected",true);
	}
	

}

