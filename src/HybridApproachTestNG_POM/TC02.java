package HybridApproachTestNG_POM;

import org.testng.annotations.Test;

public class TC02 extends genericScript
{
	@Test
	public void TC2()
	{
		String url=driver.getCurrentUrl();
		System.out.println(url);
	}
}
