package com.CaseStudyLocators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CountLinksandImages {
	public static void main(String[] args) throws InterruptedException {
	System.setProperty("webdriver.chrome,driver", "D:\\selenium Programmes\\CaseStudyForLocator\\ChromeDriverJars\\chromedriver.exe");
	ChromeDriver driver = new ChromeDriver();
	driver.get("https://www.naukri.com/");
	driver.manage().window().maximize();
	Thread.sleep(5000);
	
//	driver.findElement(By.xpath("//button[@id='onetrust-accept-btn-handler']")).click();
	
	List<WebElement> links = driver.findElements(By.tagName("a"));
	System.out.println(links.size());
	
	for(WebElement ele:links) {
		System.out.println(ele.isDisplayed());
		System.out.println(ele.isEnabled());
		System.out.println(ele.getAttribute("href"));
	}
	
	List<WebElement> Images = driver.findElements(By.tagName("img"));
	System.out.println(Images.size());
	for(WebElement ele:Images) {
		System.out.println("src" + ele.getAttribute("src"));
	
	}
}
}
