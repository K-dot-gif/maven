package org.rhfl;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class chromeLaunch {
	
	public static void main(String[] args) {
		
	System.setProperty("webdriver.chrome.driver", "C:\\selenium automation 1\\MavenProject\\driver\\chromedriver.exe");
	
	WebDriver I = new ChromeDriver();
	
	I.manage().window().maximize();
	
	I.get("www.facebook.com");
		
		
	}

}
