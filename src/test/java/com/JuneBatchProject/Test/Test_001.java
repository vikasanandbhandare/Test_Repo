package com.JuneBatchProject.Test;

import org.testng.annotations.Test;

import com.JuneBatchProject.Utility.BaseClass;

public class Test_001 extends BaseClass {

	@Test(groups= {"sanity"})
	public void verify_001() {
		System.out.println("Tc_001");	
	}
	
	@Test(groups= {"regression"})
	public void verify_002() {
		System.out.println("Tc_002");	
	}
	
	@Test(groups= {"sanity", "regression"})
	public void verify_003() {
		System.out.println("Tc_003");	
	}
	
	@Test(groups= {"sanity"})
	public void verify_004() {
		System.out.println("Tc_004");	
	}
}
