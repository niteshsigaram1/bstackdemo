package com.stackdemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage 
{
	private WebDriver driver;
	
	//constructor
	public LoginPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//locators
	@FindBy(id="signin")
	private WebElement signInBtn;
	@FindBy(id="username")
	private WebElement userName;
	@FindBy(id="password")
	private WebElement password;
	@FindBy(id="login-btn")
	private WebElement loginBtn;
	@FindBy(className="api-error")
	private WebElement errmsg;
		
	//methods
	public void signIn()
	{
		signInBtn.click();
	}
	
	public void enterData(String us, String ps) 
	{	
		userName.click();
		driver.findElement(By.xpath("//div[text()='"+us+"']")).click();
		password.click();
		driver.findElement(By.xpath("//div[text()='"+ps+"']")).click();
	}
	
	public ProductPage login()  
	{
		loginBtn.click();
		return new ProductPage(driver);
	}
	
	public boolean isErrorMessageDisplayed()
	{
		return errmsg.isDisplayed();
	}
}
