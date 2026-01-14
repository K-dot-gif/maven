package com.ncssoft;

import java.io.IOException;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.ScreenshotException;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass extends ConstantExcel{
	
	public static WebDriver driver;
	
	public static Actions  action; 
	
	public static WebDriverWait w;
	
	public JavascriptExecutor executor;
	
	public static void launchBrowser(String... args) throws IOException {
		
		if (ConstantExcel.browser.equals("chrome")) {
			
			WebDriverManager.chromedriver().setup();
			
			driver = new ChromeDriver();
		}
		
		driver.manage().window().maximize();
		
		driver.manage().deleteAllCookies();
		
		driver.navigate().to(url);
		
	}
		
}
