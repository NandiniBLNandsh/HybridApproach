package HybridApproachTestNG_POM;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class EventListener implements ITestListener
{
	public void onStart(ITestContext context)
	{
		System.out.println("The testsuite execution is started");
	}
	public void onFinish(ITestContext context)
	{
		System.out.println("The testsuite execution is Completed");
	}
	public void onTestStart(ITestResult result)
	{
		System.out.println("The testcase execution is started and test case name is "+result.getName());
	}
	public void onTestSuccess(ITestResult result)
	{
		System.out.println("The testcase execution is successfully completed and test case name is "+result.getName());
	}
	public void onTestFailure(ITestResult result)
	{
		System.out.println("The testcase execution is failed and test case name is "+result.getName());
	}
	public void onTestSkipped(ITestResult result)
	{
		System.out.println("The testcase execution is skipped and test case name is "+result.getName());
	}
}
