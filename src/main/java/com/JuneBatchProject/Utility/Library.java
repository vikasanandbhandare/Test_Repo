package com.JuneBatchProject.Utility;

import org.openqa.selenium.WebElement;

public class Library {

	public static void custom_Sendkeys(WebElement element, String ValuetobeSend) {
		
		try {
		element.sendKeys(ValuetobeSend);
	} catch (Exception e) {
		System.out.println("fail");
	}
	}
	
    public static void custom_Click(WebElement element) {
		
		try {
		element.click();
	} catch (Exception e) {
		System.out.println(e);
	}
	}
}
