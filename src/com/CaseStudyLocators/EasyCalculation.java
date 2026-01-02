package com.CaseStudyLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class EasyCalculation {

	@Test
	public void Locator() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\selenium Programmes\\CaseStudyForLocator\\ChromeDriverJars\\chromedriver.exe");
		ChromeDriver driver =new ChromeDriver();
		driver.navigate().to("https://www.easycalculation.com/date-day/age-calculator.php/");
		Thread.sleep(5000);
		driver.manage().window().maximize();
		
		//Using ID secectors;
		driver.findElement(By.id("i21")).sendKeys("3");
//		driver.findElement(By.id("i22")).sendKeys("5");
//		driver.findElement(By.id("i23")).sendKeys("2002");
		
		driver.findElement(By.xpath("//input[@id='i22']")).sendKeys("5");
		driver.findElement(By.xpath("//input[@id='i23']")).sendKeys("2002");
		driver.findElement(By.xpath("(//input[@name='but'])[1]")).click();
		

		String Age = driver.findElement(By.id("r1")).getAttribute("value");
		String Days = driver.findElement(By.id("r4")).getAttribute("value");
		String Hours = driver.findElement(By.id("r3")).getAttribute("value");
		String Minutes = driver.findElement(By.id("r2")).getAttribute("value");

		
		System.out.println("Age is : " + Age);
		System.out.println("Age in days : " + Days);
		System.out.println("Age in Hours :" + Hours);
		System.out.println("Age in Minutes : " + Minutes);

		
		driver.findElement(By.xpath("//input[@value='Reset']")).click();
		
		driver.quit();
		
		
	}
}
