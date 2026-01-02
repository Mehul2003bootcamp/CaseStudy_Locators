package com.CaseStudyLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import java.util.*;

public class FindElementsLinks {
	WebDriver driver;
	int total =0;
	
	
	@BeforeTest
	public void SetUP() {
		System.setProperty("webdriver.chrome.driver", "D:\\selenium Programmes\\CaseStudyForLocator\\ChromeDriverJars\\chromedriver.exe");
		driver =new ChromeDriver();
		driver.manage().window().maximize();
	}
	
	@Test
	public void CountLinks() throws Exception {
	driver.navigate().to("https://www.hollandandbarrett.com/");
	Thread.sleep(5000);
	driver.findElement(By.xpath("/html/body/div[3]/div[2]/div/div/div[2]/div/div/button[2]")).click();
	driver.findElement(By.linkText("Vitamins & Supplements")).click();
	
	List<WebElement> links = driver.findElements(By.xpath("//a"));
	int linkCount =links.size();
	total = total + links.size();
	System.out.println("Number of Links:" +linkCount);
	
	for(int i = 1;i<links.size();i++) {
		System.out.println(links.get(i).getText());
	}
	
	
	
		
	}
	
	@AfterTest
	public void teardown() {
		driver.quit();
	}
	
	
	}
