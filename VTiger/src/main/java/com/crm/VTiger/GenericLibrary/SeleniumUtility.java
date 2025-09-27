package com.crm.VTiger.GenericLibrary;


import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class SeleniumUtility {
	public void maximizeBrowser(WebDriver d) {
		d.manage().window().maximize();
	}
	
	public void implicitwait(WebDriver d) {
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	
	public void navigateToUrl(WebDriver d,String url) {
		d.get(url);
		
	}
	
	public void mouseHover(WebDriver d,WebElement element) {
		Actions a=new Actions(d);
		a.moveToElement(element).perform();
		
	}
	
	public void CloseTheBrowser(WebDriver d) {
		d.quit();
		
	}

}
