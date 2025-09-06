package HybridApproachTestNG_POM;

import org.testng.annotations.Test;

public class TC03 extends genericScript 
{
	@Test
	public void TC3()
	{
		loginPageObjects lp=new loginPageObjects(driver);
		lp.enterUsn();
		lp.enterPsw();
		lp.clickLogin();
	}
}
