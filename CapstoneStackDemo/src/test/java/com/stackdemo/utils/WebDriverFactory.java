package com.stackdemo.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


import io.github.bonigarcia.wdm.WebDriverManager;

public class WebDriverFactory 
{
	public static WebDriver initDriver()
	{
		WebDriverManager.chromedriver().setup();
		return new ChromeDriver();
	}
}
