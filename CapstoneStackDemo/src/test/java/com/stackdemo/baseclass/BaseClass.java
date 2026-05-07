package com.stackdemo.baseclass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.stackdemo.pages.CartPage;
import com.stackdemo.pages.CheckoutPage;
import com.stackdemo.pages.LoginPage;
import com.stackdemo.pages.ProductPage;
import com.stackdemo.utils.ExtentReportManager;
import com.stackdemo.utils.WebDriverFactory;

public class BaseClass 
{
	//Project configuration class
	
	public WebDriver driver;
	public LoginPage lp;
	public ProductPage pp;
	public CartPage cp;
	public CheckoutPage chp;
	protected static ExtentReports extent = ExtentReportManager.getReportInstance();
	protected ExtentTest test;
 
	@BeforeMethod
	public void setUp() 
	{
		driver = WebDriverFactory.initDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://bstackdemo.com/");
		
		lp = new LoginPage(driver);
		pp = new ProductPage(driver);
		cp = new CartPage(driver);
		chp = new CheckoutPage(driver);
	}
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
		extent.flush();
	}
}
