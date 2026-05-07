/* Cart Tests - 
 * TC_004: Add single item to cart 
 * TC_005: Add multiple items to cart and verify cart count
 * TC_006: Remove item from cart */
package com.stackdemo.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.stackdemo.baseclass.BaseClass;

public class CartTest extends BaseClass
{
	@BeforeMethod
    public void loginToApplication() 
	{
		lp.signIn();
		lp.enterData("demouser", "testingisfun99");
        lp.login();    
    }

	@Test
	public void TC_004_AddSingleItemToCart() 
	{
		test = extent.createTest("TC_004 - Add Single Item To Cart");
		test.info("Add one product to cart");

		pp.addProductToCartByIndex(5);
		Assert.assertEquals(pp.getCartCount(), 1, "Cart count should be 1 after adding 1 item");
		
		test.pass("Item added successfully");
	}

	@Test
	public void TC_005_AddmultipleItemsToCart() 
	{
		test = extent.createTest("TC_005 - Add Multiple Items To Cart and verify cart count");
		test.info("Add multiple products");

		pp.addProductToCartByIndex(5);
		pp.addProductToCartByIndex(8);
		pp.addProductToCartByIndex(11);
		Assert.assertEquals(pp.getCartCount(), 3, "Cart count should be 3 after adding multiple items");
		
		test.pass("Cart count verified");
	}
	
	@Test
	public void TC_006_RemoveItemFromCart() 
	{	
		test = extent.createTest("TC_006 - Remove Item From Cart");
		test.info("Remove product from cart");

		pp.addProductToCartByIndex(10);
		pp.addProductToCartByIndex(18);
		cp.removeProductFromCart();	
		Assert.assertEquals(pp.getCartCount(), 1, "Cart count should be 1 after removing one item");
		
		test.pass("Item removed successfully");
	}
}