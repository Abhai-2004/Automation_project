package page_package;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;

public class Checkout_class 
{
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"search-bar\"]/div/div[1]/div[1]/ul/li[6]/span[2]") WebElement button;
	@FindBy(xpath="//*[@id=\"cms-results\"]/div[1]/div/div/div/div/a/div[5]") WebElement button1;
	@FindBy(id="email") WebElement mail;
	@FindBy(name="full_name") WebElement name;
	@FindBy(name="contact") WebElement phone;
	@FindBy(name="departure") WebElement place;
	@FindBy(name="budget") WebElement price;
	@FindBy(id="departure_date") WebElement date;
	@FindBy(id="departure_date") WebElement date1;
	@FindBy(xpath="//*[@id=\"tour-package-container\"]/form/div[7]/div/div[2]") WebElement person;
	@FindBy(xpath="//*[@id=\"tour-package-container\"]/form/button") WebElement select;
//	@FindBy(xpath="//*[@id=\"navbar-collapsed-bar\"]/ul/li[5]") WebElement back;
//	@FindBy(xpath="//*[@id=\"navbar-collapsed-bar\"]/ul/li[5]/ul/li[7]/a/span") WebElement logout;


           public Checkout_class(WebDriver driver)
       {
	     this.driver=driver;
	       PageFactory.initElements(driver, this);
       }
           public void check() throws Exception
           {
        	 
        	   button.click();
        	   boolean s=button.isEnabled();

        	   if
       		(s==true)
       				{
       			System.out.println("button is selected");
       		}
       		else
       		{
       			System.out.println("button is not  selected");
       		}
        	   button.isSelected();
        	   Thread.sleep(2000);
        	   System.out.println("Button is selected");
        	   button1.click();
        	   mail.sendKeys("dicruze26@gmail.com");
        	   name.sendKeys("abhi");
        	   phone.sendKeys("8129304563");
        	   place.sendKeys("Aluva");
        	   price.sendKeys("20000");
        	   
           }
           public void dates() throws Exception
           {
        	   Thread.sleep(2000);
        	   date.click();
        	   Thread.sleep(2000);
        	   date1.click();
        	   Thread.sleep(2000);
        	   person.click();
        	   select.click();
        	   Thread.sleep(2000);
        	   driver.navigate().back();
        	   Thread.sleep(2000);
        	  
        	  
           }
           
          
				

			
			
		   
}