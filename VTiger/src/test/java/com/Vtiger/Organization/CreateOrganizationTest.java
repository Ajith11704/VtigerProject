package com.Vtiger.Organization;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.VTger.ObjectRepository.HomePage;
import com.crm.VTiger.GenericLibrary.BaseClass;
import com.crm.VTiger.GenericLibrary.FileUtility;
import com.crm.VTiger.GenericLibrary.ListenerImplementation;
@Listeners(ListenerImplementation.class)

public class CreateOrganizationTest extends BaseClass{
	@Test
	private void createOrg() {
		HomePage hp=new HomePage(d);
		hp.ClickOnOrganization(d);
		OrganizationPage op=new OrganizationPage(d);
		FileUtility f=new FileUtility();
		javaUtility jutil=new javaUtility();
		int ran=jutil.getrandom

}
