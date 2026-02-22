package com.adactinhotelapp.Factory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.adactinhotelapp.exceptions.FrameworkExceptions;

public class DriverFactory {
	public WebDriver driver;
	public Properties configProp;
	
	public WebDriver initDriver(Properties configProp ) {
		
		String browserName =configProp.getProperty("browser");
		
		switch (browserName.toLowerCase()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
			
		case "firefox":
			driver = new FirefoxDriver();
			break;
			
		case "edge":
			driver = new EdgeDriver();
			break;
		default:
			FrameworkExceptions Fe=new FrameworkExceptions("Please pass the right browser choose chrome/firefox/edge");
			throw new FrameworkExceptions("Invalid browser Exception");
		}
		
		return driver;
		
	}
	
	public Properties initProp() {
		
		
		FileInputStream fis = null;
		try {
			 fis = new FileInputStream("src\\test\\resources\\config\\qa.config.properties");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		configProp = new Properties();
		try {
			configProp.load(fis);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return configProp;
		
	}
}
