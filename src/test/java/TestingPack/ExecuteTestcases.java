package TestingPack;

import java.awt.AWTException;
import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import BasePack.BaseClass;

public class ExecuteTestcases extends BaseClass{
	
	@Test
	public void Mytestcases() throws InterruptedException, AWTException, IOException
	{
		Scripting S  = new Scripting();
		S.Login();
		//S.oneemployee();
		//S.oneexcelemp();
		//S.mulemp();
	}
	 
}
