package TestingPack;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

public class Scripting extends ReusedMethods {
	
	 public void Login() throws IOException {
		  driver.get(obj.getProperty("URL"));
		  xp("XUN").sendKeys(obj.getProperty("UN"));
		  xp("XPWD").sendKeys(obj.getProperty("PWD"));
		  xp("XSUB").click();
		  ss("AfterLogin");
	  }
	 
	 //add one empolyee
	 public void oneemployee() throws InterruptedException, AWTException
	 {
		 t(2);
		 Actions A = new Actions(driver);
		 A.moveToElement(xp("XPIM")).perform();
		 t(1);
		 xp("XADD").click();
		 t(1);
		 driver.switchTo().frame(xp("XFRAME"));
		 t(1);
		 xp("XID").clear();
		 xp("XID").sendKeys("775533");
		 xp("XLAST").sendKeys("Mango");
		 xp("XFIRST").sendKeys("Orange");
		 xp("XMID").sendKeys("Good");
		 xp("XNICK").sendKeys("Morning");
		 
		 
		 t(1);
		 
		 A.moveToElement(xp("XPHOTO")).click().perform();
		 t(1);
		 StringSelection ss = new StringSelection("C:\\My Personal\\Batches\\Batch106_11AM_Automation\\Images\\Data Types.jpg");
		 Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
		 
		 t(1);
		 
		 Robot R = new Robot();
		 R.keyPress(KeyEvent.VK_CONTROL);
		 R.keyPress(KeyEvent.VK_V);
		 R.keyRelease(KeyEvent.VK_CONTROL);
		 R.keyRelease(KeyEvent.VK_V);
		 
		 t(1);
		 R.keyPress(KeyEvent.VK_ENTER);
		 R.keyRelease(KeyEvent.VK_ENTER);
		 
		 t(1);
		 
		 xp("XSAVE").click();
		 
		 t(5);
		 
		 
		 xp("XBACK").click();
		 
	}
	 
	//add one excel empolyee
	public void oneexcelemp() throws InterruptedException, AWTException, IOException
	{
		FileInputStream fis = new FileInputStream("C:\\ApiProject\\Batch100_10AM_OrangeHRM\\src\\data\\java\\DataPack\\OrangeHRMData10AM.xlsx");
		XSSFWorkbook w = new XSSFWorkbook(fis);
		XSSFSheet sht = w.getSheet("CreateEmployee");
		
		//String eid = sht.getRow(1).getCell(0).getStringCellValue();
		int eid =  (int) sht.getRow(1).getCell(0).getNumericCellValue();
		String efirst = sht.getRow(1).getCell(1).getStringCellValue();
		String elast = sht.getRow(1).getCell(2).getStringCellValue();
		String emid = sht.getRow(1).getCell(3).getStringCellValue();
		String enick = sht.getRow(1).getCell(4).getStringCellValue();
		
		t(2);
			 Actions A = new Actions(driver);
			 A.moveToElement(xp("XPIM")).perform();
			 t(1);
			 xp("XADD").click();
			 t(1);
			 driver.switchTo().frame(xp("XFRAME"));
			 t(1);
			 xp("XID").clear();
			 xp("XID").sendKeys(String.valueOf(eid));
			 xp("XLAST").sendKeys(elast);
			 xp("XFIRST").sendKeys(efirst);
			 xp("XMID").sendKeys(emid);
			 xp("XNICK").sendKeys(enick);
			 
			 
			 t(1);
			 
			 A.moveToElement(xp("XPHOTO")).click().perform();
			 t(1);
			 StringSelection ss = new StringSelection("C:\\My Personal\\Batches\\Batch106_11AM_Automation\\Images\\Data Types.jpg");
			 Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
			 
			 t(1);
			 
			 Robot R = new Robot();
			 R.keyPress(KeyEvent.VK_CONTROL);
			 R.keyPress(KeyEvent.VK_V);
			 R.keyRelease(KeyEvent.VK_CONTROL);
			 R.keyRelease(KeyEvent.VK_V);
			 
			 t(1);
			 R.keyPress(KeyEvent.VK_ENTER);
			 R.keyRelease(KeyEvent.VK_ENTER);
			 
			 t(1);
			 
			 xp("XSAVE").click();
			 
			 t(5);
			 
			 
			 xp("XBACK").click();
			 
		}
	
	//add multiple empolyees
		public void mulemp() throws InterruptedException, AWTException, IOException
		{
			FileInputStream fis = new FileInputStream("C:\\ApiProject\\Batch100_10AM_OrangeHRM\\src\\data\\java\\DataPack\\OrangeHRMData10AM.xlsx");
			XSSFWorkbook w = new XSSFWorkbook(fis);
			XSSFSheet sht = w.getSheet("CreateEmployee");
			
			for(int y = 1 ; y <= sht.getLastRowNum(); y++)
			{
			
			//String eid = sht.getRow(1).getCell(0).getStringCellValue();
			int eid =  (int) sht.getRow(y).getCell(0).getNumericCellValue();
			String efirst = sht.getRow(y).getCell(1).getStringCellValue();
			String elast = sht.getRow(y).getCell(2).getStringCellValue();
			String emid = sht.getRow(y).getCell(3).getStringCellValue();
			String enick = sht.getRow(y).getCell(4).getStringCellValue();
			
			t(2);
				 Actions A = new Actions(driver);
				 A.moveToElement(xp("XPIM")).perform();
				 t(1);
				 xp("XADD").click();
				 t(1);
				 driver.switchTo().frame(xp("XFRAME"));
				 t(1);
				 xp("XID").clear();
				 xp("XID").sendKeys(String.valueOf(eid));
				 xp("XLAST").sendKeys(elast);
				 xp("XFIRST").sendKeys(efirst);
				 xp("XMID").sendKeys(emid);
				 xp("XNICK").sendKeys(enick);
				 
				 
				 t(1);
				 
				 A.moveToElement(xp("XPHOTO")).click().perform();
				 t(1);
				 StringSelection ss = new StringSelection("C:\\ApiProject\\Batch100_10AM_OrangeHRM\\EmpPhotos\\" +efirst +".jpg");
				 Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
				 
				 t(1);
				 
				 Robot R = new Robot();
				 R.keyPress(KeyEvent.VK_CONTROL);
				 R.keyPress(KeyEvent.VK_V);
				 R.keyRelease(KeyEvent.VK_CONTROL);
				 R.keyRelease(KeyEvent.VK_V);
				 
				 t(1);
				 R.keyPress(KeyEvent.VK_ENTER);
				 R.keyRelease(KeyEvent.VK_ENTER);
				 
				 t(1);
				 ss(efirst+"_Before Save");
				 xp("XSAVE").click();
				 
				 t(3);
				 ss(efirst+"_After Save");
				 
				 xp("XBACK").click();
				 driver.switchTo().defaultContent();
				 t(1);
				 ss(efirst+"_After Add");
				 System.out.println("---Employee with name " +efirst +" added successfully");
				 
			} //for loop end
			
	} //method end
		
		
	 
	 

} //class end
