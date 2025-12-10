package base_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class Base_class
{
	public static WebDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.tripoto.com/");
		driver.manage().window().maximize();
		
		
	}
	@AfterTest
	public void tearup()
	{
		driver.quit();
	}

}
