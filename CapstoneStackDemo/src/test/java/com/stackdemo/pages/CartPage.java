package com.stackdemo.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage 
{
	private WebDriver driver;
	WebDriverWait wait;
	
	//constructor
	public CartPage(WebDriver driver)
	{
		this.driver = driver;
		this.wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}
	
	//locators
	@FindBy(className="shelf-item__del")
	private WebElement removeButton;
	@FindBy(className="bag__quantity")
	private WebElement cartCount;
	@FindBy(xpath="//div[text()='Checkout']")
	private WebElement checkout;
	@FindBy(xpath="//button[text()='Continue Shopping']")
    private WebElement continueShoppingBtn;

	//methods
	public void removeProductFromCart()
	{
	    wait.until(ExpectedConditions.visibilityOf(cartCount));
		removeButton.click();
	}
	
	public boolean isCheckoutBlockedForEmptyCart()
	{
		String count = cartCount.getText();
		if(count.equals("0"))
		{
			return false;
		}
		return (continueShoppingBtn.isDisplayed() && continueShoppingBtn.isEnabled());
	}
		
	public CheckoutPage checkout() 
	{
		checkout.click();
		return new CheckoutPage(driver);
	}
}