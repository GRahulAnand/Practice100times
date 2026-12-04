package excelDataDriven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FaceBook 
{

	public static void main(String[] args) throws Exception 
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		ExcelAPI e=new ExcelAPI("./src/test/java/excelDataDriven/testdata1.xlsx");
		
		for(int i=1;i<e.getRowCount("login");i++)
		{
		driver.findElement(By.xpath("//input[@name='email']")).clear();
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys(e.getCellData("login", "UserName", i));
		
		driver.findElement(By.xpath("//input[@type='password']")).clear();
		
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys(e.getCellData("login", "Passsword", i));
		Thread.sleep(3000);
		
		}
	}

}
