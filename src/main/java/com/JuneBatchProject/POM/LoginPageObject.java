package com.JuneBatchProject.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class LoginPageObject {
	
	WebDriver driver;
	
	@FindBy(how=How.XPATH,using="//input[@id='email']")
    private WebElement txt_email;              //data hiding
	
	@FindBy(how=How.XPATH,using="//input[@id='pass']")
    private WebElement txt_password;           //data hiding
	
	@FindBy(how=How.XPATH,using="//button[@name='login']")
    private WebElement btn_login;            //data hiding
	
	
	public void LoginPageObject(WebDriver driver) {
		this.driver=driver;
	}

	public WebElement getTxt_email() {
		return txt_email;
	}

	public void setTxt_email(WebElement txt_email) {
		this.txt_email = txt_email;
	}

	public WebElement getTxt_password() {
		return txt_password;
	}

	public void setTxt_password(WebElement txt_password) {
		this.txt_password = txt_password;
	}

	public WebElement getBtn_login() {
		return btn_login;
	}

	public void setBtn_login(WebElement btn_login) {
		this.btn_login = btn_login;
	}
}
