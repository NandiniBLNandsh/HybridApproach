package HybridApproachTestNG_POM;

import org.testng.annotations.Test;

//Signup
public class ExclusionGroup1 
{
	@Test(groups="smokeTC")
	public void tc1()
	{
		System.out.println("This is tc1");
	}
	@Test(groups={"functionalTC", "smokeTC"})
	public void tc2()
	{
		System.out.println("This is tc2");
	}
	@Test(groups={"integrationTC", "smokeTC"})
	public void tc3()
	{
		System.out.println("This is tc3");
	}
	@Test(groups="E2ETC")
	public void tc4()
	{
		System.out.println("This is tc4");
	}

}
