package org.eTHICFlow;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;
import org.xl.ExcelsheetReader;
import com.aventstack.extentreports.Main;
import com.github.dockerjava.api.model.Driver;
import com.ncssoft.BaseClass;

public class EthicPositiveFlow extends BaseClass {
	
	@Test
	public void launchingTheChromeBrowser() throws InterruptedException, IOException {
		launchBrowser();
		WebElement user = driver.findElement(By.xpath("(//input[@id='userid'])"));
		user.sendKeys("NCS1");
		Thread.sleep(1000);
		WebElement pass = driver.findElement(By.xpath("(//input[@id='passwd'])"));
		pass.sendKeys("1234");
		Thread.sleep(1000);
		WebElement login = driver.findElement(By.xpath("(//button[@type='button'])"));
		login.click();	
		Thread.sleep(3000);
		if (!(ExpectedConditions.alertIsPresent()==null)) {
			driver.switchTo().alert().accept();
		}
			
		
	}
}
