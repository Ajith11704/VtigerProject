package com.crm.VTiger.Practice;

import org.testng.Reporter;
import org.testng.annotations.Test;

import com.crm.VTiger.GenericLibrary.BaseClass;

public class Demo1 extends BaseClass{
	@Test
	public void create() {
		Reporter.log("created success,true");
	}

}
