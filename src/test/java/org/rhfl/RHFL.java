package org.rhfl;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.ncssoft.BaseClass;



public class RHFL   {
	
	public static void main(String[] args) throws InterruptedException, IOException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\selenium automation 1\\MavenProject\\driver\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver(); 
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.manage().window().maximize();
		driver.get("http://192.9.200.20:8081/PNB_CLPC/login.htm");
		
		driver.findElement(By.id("userid")).sendKeys("COUSER");
		driver.findElement(By.id("passwd")).sendKeys("1234");
		
		driver.findElement(By.xpath("(//button[@type='button'])")).click(); 
		
	
		try {
            driver.switchTo().alert().accept();
        }catch(Exception e) {}
		
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("(//i[@class='fa fa-history fa-2x'])[2]")).click(); 
		//driver.findElement(By.xpath("//body/div[4]/div[2]/div[1]/div[1]/div[1]/ul[1]/li[1]/ul[1]/li[5]/a[1]")).click();
		//driver.findElement(By.xpath("//body/div[4]/div[2]/div[1]/div[1]/div[1]/ul[1]/li[1]/ul[1]/li[5]/ul[1]/li[2]/a[1]")).click();
		
		
	}

}
