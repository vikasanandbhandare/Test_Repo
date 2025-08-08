package com.JuneBatchProject.Test;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.JuneBatchProject.POM.LoginPageObject;
import com.JuneBatchProject.Utility.BaseClass;

public class LoginTest extends BaseClass{

	@Test
	public void verify_logintest_tc001() {
		LoginPageObject login = PageFactory.initElements(driver, LoginPageObject.class);
		login.getTxt_email().sendKeys(excel.getStringData("Sheet1", 0, 1));
		login.getTxt_password().sendKeys(excel.getStringData("Sheet1", 1, 1));
		login.getBtn_login().click();
	}
}
