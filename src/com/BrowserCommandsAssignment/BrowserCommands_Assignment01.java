package com.BrowserCommandsAssignment;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class BrowserCommands_Assignment01 {

	WebDriver driver;

	String[] urls = { "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login",
			"https://demo.opencart.com/", "http://www.bing.com", "https://www.freecrm.com/" };

	String[] actualTitles = { "OrangeHRM", "Your Store", "Search - Microsoft Bing",
			"#1 Free CRM Business Software - Free Forever" };

	List<String> expectedTitle = new ArrayList<>();
	
	List<String> expectedUrls = new ArrayList<>();

	@Test
	public void ChromeBrowserTest() {

		driver = new ChromeDriver();

		for (String str : urls) {
			driver.get(str);
			driver.manage().window().maximize();

			// fetch title
			String tempTitle = driver.getTitle();
			expectedTitle.add(tempTitle);
			
			//fetch URL of opened window
			String tempUrl = driver.getCurrentUrl();
			expectedUrls.add(tempUrl);

		}

		boolean allMatch = true;
		boolean urlAllMatch = true;
        
		//matching the titles
		if (expectedTitle.size() == actualTitles.length) {

			for (int i = 0; i < actualTitles.length; i++) {
				String actual = actualTitles[i];
				String expected = expectedTitle.get(i);
				if (!actual.equals(expected)) {
					System.out.printf("Mismatched at index: ", i, expected, actual);
					allMatch = false;
				}
			}
		}
		
		//matching URLS
		if (expectedUrls.size() == urls.length) {

			for (int i = 0; i < urls.length; i++) {
				String actual = urls[i];
				String expected = expectedUrls.get(i);
				if (!actual.equals(expected)) {
					System.out.printf("Mismatched at index: ", i, expected, actual);
					allMatch = false;
				}
			}
		}
        
		if(urlAllMatch) {
			System.out.println("All urls matched.");
		}
		
		if (allMatch) {
			System.out.println("All titles matched.");
		}
		
		driver.quit();

	}
	
	@Test 
	public void FirefoxBrowserTest() {
		driver = new FirefoxDriver();

		for (String str : urls) {
			driver.get(str);
			driver.manage().window().maximize();

			// fetch title
			String tempTitle = driver.getTitle();
			expectedTitle.add(tempTitle);

		}

		boolean allMatch = true;
		boolean urlAllMatch = true;
        
		// matching the titles
		if (expectedTitle.size() == actualTitles.length) {

			for (int i = 0; i < actualTitles.length; i++) {
				String actual = actualTitles[i];
				String expected = expectedTitle.get(i);
				if (!actual.equals(expected)) {
					System.out.printf("Mismatched at index: ", i, expected, actual);
					allMatch = false;
				}
			}
		}
		
		//matching URLS
		if (expectedUrls.size() == urls.length) {

			for (int i = 0; i < urls.length; i++) {
				String actual = urls[i];
				String expected = expectedUrls.get(i);
				if (!actual.equals(expected)) {
					System.out.printf("Mismatched at index: ", i, expected, actual);
					allMatch = false;
				}
			}
		}
        
		if(urlAllMatch) {
			System.out.println("All urls matched.");
		}
		
		if (allMatch) {
			System.out.println("All titles matched.");
		}
		
		driver.quit();
	}
	
	@Test 
	public void EdgeBrowserTest() {
		
		driver = new EdgeDriver();

		for (String str : urls) {
			driver.get(str);
			driver.manage().window().maximize();

			// fetch title
			String tempTitle = driver.getTitle();
			expectedTitle.add(tempTitle);

		}

		boolean allMatch = true;
		boolean urlAllMatch = true;
        
		//matching titles
		if (expectedTitle.size() == actualTitles.length) {

			for (int i = 0; i < actualTitles.length; i++) {
				String actual = actualTitles[i];
				String expected = expectedTitle.get(i);
				if (!actual.equals(expected)) {
					System.out.printf("Mismatched at index: ", i, expected, actual);
					allMatch = false;
				}
			}
		}
		
		//matching URLS
		if (expectedUrls.size() == urls.length) {

			for (int i = 0; i < urls.length; i++) {
				String actual = urls[i];
				String expected = expectedUrls.get(i);
				if (!actual.equals(expected)) {
					System.out.printf("Mismatched at index: ", i, expected, actual);
					allMatch = false;
				}
			}
		}
        
		if(urlAllMatch) {
			System.out.println("All urls matched.");
		}

		if (allMatch) {
			System.out.println("All titles matched.");
		} 
		
		driver.quit();
	}
	
	

}
