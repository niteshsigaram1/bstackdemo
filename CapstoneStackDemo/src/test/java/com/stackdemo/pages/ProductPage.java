package com.stackdemo.pages;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage
{
	private WebDriver driver;	
	
	//constructor
	public ProductPage(WebDriver driver)
	{	
		this.driver = driver;	
		PageFactory.initElements(driver,this);
	}	
	
	//locators
	@FindBy(className="shelf-container")
	private WebElement productList;
	@FindBy(xpath="//div[text()='Add to cart']")
	private List<WebElement> addToCartBtns;
	@FindBy(className="float-cart__content")
	private WebElement floatCart;
	@FindBy(className="bag__quantity")
	private WebElement cartCount;	
	
	//methods
	public boolean isProductListDisplayed() 
	{
	    return productList.isDisplayed();
	}
	public void addProductToCartByIndex(int index) 
	{
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()", addToCartBtns.get(index));
	}
	public int getCartCount() 
	{
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()", floatCart);
		
	    return Integer.parseInt(cartCount.getText());
	}
}
