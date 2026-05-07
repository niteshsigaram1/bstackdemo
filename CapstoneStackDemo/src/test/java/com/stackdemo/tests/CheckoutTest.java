/* Checkout Tests 
 * TC_007: Place order with valid details
 * TC_008: Checkout flow without adding items (negative test) */

package com.stackdemo.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.stackdemo.baseclass.BaseClass;

public class CheckoutTest extends BaseClass
{
	@BeforeMethod
    public void loginToApplication() 
	{
		lp.signIn();
		lp.enterData("demouser", "testingisfun99");
        lp.login();        
    }
	
  @Test
  public void TC_007_confirmCheckout()
  {
	  test = extent.createTest("TC_007 - Place order with valid details");
	  test.info("Enter checkout details");

	  pp.addProductToCartByIndex(10);
      pp.addProductToCartByIndex(18);
	  cp.checkout();
	  chp.enterShippingDetails("Rohit", "Sharma", "58, Taj Street", "Maharastra", "123456");
	  Assert.assertTrue(chp.isShippingConfirmed(), "Order Confirmation Successfull");
	  chp.getTotalPriceAndOrderno();
	  chp.logout();
	  
	  test.pass("Order placed successfully");
  }
  
  @Test
  public void TC_008_checkoutWithoutItems() 
  {
      test = extent.createTest("TC_008 - Checkout flow without adding items");
      test.info("Try checkout with empty cart");
      
      pp.addProductToCartByIndex(10);
      cp.removeProductFromCart();
      cp.isCheckoutBlockedForEmptyCart();
      
      test.pass("checkout blocked as expected");
  }
}


