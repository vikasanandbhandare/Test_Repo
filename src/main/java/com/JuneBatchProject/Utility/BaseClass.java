package com.JuneBatchProject.Utility;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

public class BaseClass {
	
	public static WebDriver driver;
	public static ConfigDataProvider config;
	public static ExcelDataProvider excel;

	@BeforeSuite
	public void BS() throws Exception {
		System.out.println(" i am before suite");
		config = new ConfigDataProvider();
		excel = new ExcelDataProvider();
	}	
	
	@BeforeTest
	public void BT() {
		System.out.println(" i am before test");
	}	
	
	@BeforeClass
	public void BC() {
		System.out.println(" i am before class");
	}	
	
	@BeforeMethod
	public void setUp(){
		
		System.out.println("browser open");
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@AfterMethod
	public void tearDown() {
		System.out.println("browser closed");
		
		driver.quit();
	}
	
	@AfterClass
	public void AC() {
		System.out.println(" i am after class");
	}	
	
	@AfterTest
	public void AT() {
		System.out.println(" i am after test");
	}	
	
	@AfterSuite
	public void AS() {
		System.out.println(" i am after suite");
	}	
}
