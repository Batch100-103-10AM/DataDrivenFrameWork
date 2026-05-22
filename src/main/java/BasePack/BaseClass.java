package BasePack;

import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

public class BaseClass {
	public static WebDriver driver;
	public static Properties obj;
  @BeforeClass
  public void OpenBro() throws IOException {
	  System.setProperty("webdriver.chrome.driver", "C:\\ApiProject\\Batch100_10AM_OrangeHRM\\MyBrowser\\chromedriver.exe");
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  
	  FileInputStream f = new FileInputStream("C:\\ApiProject\\Batch100_10AM_OrangeHRM\\src\\data\\java\\DataPack\\InputData");
	  
	  obj = new Properties();
	  obj.load(f);   //flat file data loaded to properties
	  
	
	  
	  
	  
	  
	  
	  
	  
	  
  }
  
  
  @AfterMethod
  public void closeBro() {
	  //driver.quit();
	  System.out.println("Test Cases are executed successfully");
  }



}
