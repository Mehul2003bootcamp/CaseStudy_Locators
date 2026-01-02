package com.CaseStudyLocators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class EasyCalculationEdge {
	@Test
	public void Locator() throws InterruptedException {
		System.setProperty("webdriver.edge.driver", "D:\\selenium Programmes\\CaseStudyForLocator\\ChromeDriverJars\\chromedriver.exe");
		EdgeDriver driver =new EdgeDriver();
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
		
		//No of Links and Images.
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("Number of Links : "+links.size());
		int MinLink=Math.min(10, links.size());
		for(int i=0;i<MinLink;i++) {
			if(links.get(i).getText() != null) {
				System.out.println(links.get(i).getText());
			}
		}
		
		List<WebElement> Images = driver.findElements(By.tagName("img"));
		System.out.println("Number of Images : "+Images.size());
		int MinImg=Math.min(5, links.size());
		for(int i=0;i<MinImg;i++) {
			System.out.println(Images.get(i).getText());
		}
		
		
		
		

		
		driver.findElement(By.xpath("//input[@value='Reset']")).click();
		
		driver.quit();
		
		
	}

}
