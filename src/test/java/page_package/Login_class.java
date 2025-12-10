package page_package;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_class 
{
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"navbar-collapsed-bar\"]/ul/li[5]/a") WebElement button;
	@FindBy(name="username") WebElement email;
	@FindBy(name="password") WebElement password; 
	@FindBy(xpath="//*[@id=\"loginModal\"]/form/p/button") WebElement login;
	
	public Login_class(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void setup(String name , String pass) throws Exception 
	{
		
		button.click();
		Thread.sleep(2000);
		email.sendKeys(name);
		password.sendKeys(pass);
		
	}
	public void login() throws Exception
	{
		
		login.click();
		Thread.sleep(2000);
	}
	public void screenshot() throws Exception
    {
		Thread.sleep(2000);
 	   File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s,new File("C:\\Users\\abhai\\OneDrive\\Desktop\\projectscreenshort\\automation.png"));
		System.out.println("screenshot saved successfully");
		
    }
		
	}
	


