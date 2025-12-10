package page_package;

import java.util.List;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;


public class Home_class
{
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"navbar-collapsed-bar\"]/ul/li[4]/a") WebElement dropdown;
	@FindBy(xpath="//*[@id=\"navbar-collapsed-bar\"]/ul/li[4]/ul/li[2]/a") WebElement upload;
	@FindBy(xpath="//*[@id=\"root\"]/div/div[1]/div[2]/div/div[2]/input") WebElement method;
	@FindBy(xpath="//*[@id=\"root\"]/div/div[1]/textarea") WebElement title;
	@FindBy(xpath="//*[@id=\"photoLocation\"]") WebElement location;
	@FindBy(xpath="//*[@id=\"root\"]/div/div[1]/div[3]/button") WebElement button;
	@FindBy(xpath="//*[@id=\"navbar-collapsed-bar\"]/ul/li[3]/a") WebElement pack;
	
	public Home_class(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void drop() throws Exception
	{
		Thread.sleep(3000);
		dropdown.click();
		Thread.sleep(2000);
		upload.click();
		Thread.sleep(3000);
		method.sendKeys("C:\\Users\\abhai\\Downloads\\spiderman.jpg");
		System.out.println("file uploaded successfully");
		title.sendKeys("spiderman");
		location.click();
		location.sendKeys("nepal");
		button.click();
		pack.click();
    }
	
}
