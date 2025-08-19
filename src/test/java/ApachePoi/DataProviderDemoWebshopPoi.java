package ApachePoi;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDemoWebshopPoi {
	
	@DataProvider(name= "registerpage")
	public Object[][] DWs() throws EncryptedDocumentException, IOException
	{
		String path = "./Test_Data/DWSSample.xlsx";
		//FileInputStream fis = new FileInputStream(new File(path));
		FileInputStream fis = new FileInputStream(new File(path));
		Workbook workbook = WorkbookFactory.create(fis);
		org.apache.poi.ss.usermodel.Sheet sheet =workbook.getSheet("RegisterTc");
		
		int Rowcount=sheet.getPhysicalNumberOfRows();
		int Cellcount=sheet.getRow(0).getPhysicalNumberOfCells();
		System.out.println(Rowcount);
		System.out.println(Cellcount);
		
		Object[][] data = new Object[Rowcount-1][Cellcount];
		for (int i = 1; i < Rowcount; i++) {
			for (int j = 0; j < Cellcount; j++) {
				data[i-1][j]=sheet.getRow(i).getCell(j).toString();
			}
			
		}
		return data;
		
	}
		@Test(dataProvider = "registerpage")
		public void register(String firstname,String lastname,String email,String password,String cpassword)
		{
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://demowebshop.tricentis.com/");
			
			driver.findElement(By.partialLinkText("Register")).click();
			driver.findElement(By.id("gender-female")).click();
			driver.findElement(By.id("FirstName")).sendKeys(firstname);
			driver.findElement(By.id("LastName")).sendKeys(lastname);
			driver.findElement(By.id("Email")).sendKeys(email);
			driver.findElement(By.id("Password")).sendKeys(password);
			driver.findElement(By.id("ConfirmPassword")).sendKeys(cpassword);
			
			driver.findElement(By.id("register-button")).click();
			
		}
	
	

}
