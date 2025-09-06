package HybridApproachTestNG_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginPageObjects 
{
	//declaration
	@FindBy(id="email")
	private WebElement usnTf;
	@FindBy(id="pass")
	private WebElement pswTf;
	@FindBy(name="login")
	private WebElement loginBtn;
	
	//initialization
	loginPageObjects(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	//utilization
	public void enterUsn()
	{
		usnTf.sendKeys("admin@gmail.com");
	}
	public void enterPsw()
	{
		pswTf.sendKeys("******");
	}
	public void clickLogin()
	{
		loginBtn.click();
	}
}