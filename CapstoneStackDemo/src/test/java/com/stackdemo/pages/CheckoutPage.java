package com.stackdemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage 
{
	WebDriver driver;
	
	//constructor
	public CheckoutPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="firstNameInput")
	private WebElement fname;
	@FindBy(id="lastNameInput")
	private WebElement lname;
	@FindBy(id="addressLine1Input")
	private WebElement addressLine; 
	@FindBy(id="provinceInput")
	private WebElement province;
	@FindBy(id="postCodeInput")
	private WebElement postCode;
	@FindBy(id="checkout-shipping-continue")
	private WebElement submitBtn;
	@FindBy(id="confirmation-message")
	private WebElement confirmationMsg;
	@FindBy(xpath="//span[@class=\"cart-priceItem-value\"]/span")
	private WebElement totalPrice;
	@FindBy(xpath="//a/button")
	private WebElement continueBtn;
	@FindBy(xpath="//div[@class=\"checkout-form\"]/div/strong")
	private WebElement orderNo;
	@FindBy(id="signin")
	private WebElement logout;
	
	public void enterShippingDetails(String nm, String sn, String addr, String st, String pin)
	{
		fname.sendKeys(nm);
		lname.sendKeys(sn);
		addressLine.sendKeys(addr);
		province.sendKeys(st);
		postCode.sendKeys(pin);
	}
	
	public boolean isShippingConfirmed()
	{
		submitBtn.submit();
		return confirmationMsg.getText().contains("Your Order has been successfully placed.");
	}	
	public void getTotalPriceAndOrderno()
	{
		System.out.println("Bill amount in $ : " +totalPrice.getText());
		System.out.println("Your order number is : "+orderNo.getText());
	}
	
	public void logout()
	{
		continueBtn.click();
		logout.click();
	}
	
}