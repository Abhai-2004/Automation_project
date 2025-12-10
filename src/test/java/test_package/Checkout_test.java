package test_package;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

import base_package.Base_class;
import page_package.Checkout_class;
import page_package.Home_class;
import page_package.Login_class;

public class Checkout_test extends Base_class
{
	@Test
	public void display() throws Exception
	{
		Login_class ob=new Login_class(driver);
		FileInputStream f=new FileInputStream("C:\\Users\\abhai\\Desktop\\finalproject.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(f);
		XSSFSheet sh=wb.getSheet("finalproject");
		int rowcount=sh.getLastRowNum();
		for(int i=4;i<=rowcount;i++)
		{
			String username=sh.getRow(i).getCell(0).getStringCellValue();
			String password=sh.getRow(i).getCell(1).getStringCellValue();
			System.out.println("username:"+username);
			System.out.println("password:"+password);
			ob.setup(username,password);
			ob.login();
			String expectedurl="https://www.tripoto.com/";
			String actualurl=driver.getCurrentUrl();
			System.out.println(actualurl);
			if(actualurl.equals(expectedurl))
			{
				System.out.println("login successfull");
			}
			else
			{
				System.out.println("login unsuccessfull");
			}
			ob.screenshot();
			Home_class obj=new Home_class(driver);
			obj.drop();
			
			Checkout_class obj1=new Checkout_class(driver);
			obj1.check();
			obj1.dates();
			obj1.dates();
			
	}

}
}

