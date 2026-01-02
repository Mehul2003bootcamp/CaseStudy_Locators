package com.CaseStudyLocators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class PartialLinkText {
	WebDriver driver;
	int total=0;
	
	@BeforeTest
	public void SetUP() {
		System.setProperty("webdriver.chrome.driver", "D:\\selenium Programmes\\CaseStudyForLocator\\ChromeDriverJars\\chromedriver.exe");
		driver =new ChromeDriver();
		
		driver.manage().window().maximize();
	}
	
	@Test
	public void CountPartialLinks() throws Exception {
		driver.navigate().to("https://www.hollandandbarrett.com/");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[@id='onetrust-accept-btn-handler']")).click();
		driver.findElement(By.partialLinkText("Vitamins")).click();
		
		List<WebElement> links = driver.findElements(By.xpath("//a"));
		int linkCount =links.size();
		
		System.out.println("Number of Links:" +linkCount);
		
		for(int i = 1;i<links.size();i++) {
			System.out.println(links.get(i).getText());
			
			String str =links.get(i).getText();
			String str1="Vitamins";
			if(str == str1) {
				driver.findElement(By.linkText("Vitamins")).click();
			}
		}
	}
	

	@AfterTest
	public void teardown() {
		driver.quit();
	}


}
