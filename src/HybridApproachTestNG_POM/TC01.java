
package HybridApproachTestNG_POM;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TC01 extends genericScript
{
	@Test
	public void TC1()
	{
		String title=driver.getTitle();
		System.out.println(title);
		Assert.fail();
	}
}
