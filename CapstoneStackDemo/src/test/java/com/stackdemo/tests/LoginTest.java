/* Login Tests - 
 * TC_001: Login with valid credentials (username: demouser, password: testingisfun99)  
 * TC_002: Login with invalid credentials 
 * TC_003: Login with empty username/password */

package com.stackdemo.tests;

import org.testng.annotations.Test;
import org.testng.Assert;

import com.stackdemo.baseclass.BaseClass;

public class LoginTest extends BaseClass
{
  @Test
  public void TC_001_ValidLogin() 
  {
	  test = extent.createTest("TC_001 : Login with valid credentials");
	  test.info("Enter the valid username and password");
	  
	  lp.signIn();
	  lp.enterData("demouser","testingisfun99");
	  lp.login();
	  Assert.assertTrue(pp.isProductListDisplayed(),
			  "Login should be successful with valid credentials");
	  
	  test.pass("Login successful");
  }
  
  @Test
  public void TC_002_InValidLogin() 
  {
	  test = extent.createTest("TC_002 - Login with invalid credentials");
	  test.info("Enter invalid credentials");

	  lp.signIn();
	  lp.enterData("locked_user","testingisfun99");
	  lp.login();
	  Assert.assertTrue(lp.isErrorMessageDisplayed(), 
			  "Error message should be displayed for invalid login");
	  
	  test.pass("Error message displayed");
  }
  
  @Test
  public void TC_003_EmptyCredentialsLogin() 
  {
	  test = extent.createTest("TC_003 - Login with empty credentials");
	  test.info("Click login without credentials");

	  lp.signIn();
	  lp.login();
	  Assert.assertTrue(lp.isErrorMessageDisplayed(), 
			  "Error message should be displayed for empty credentials login");	  
	  
	  test.pass("Validation message displayed");
  }
}
