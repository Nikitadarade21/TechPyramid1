package ApachePoi;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Driver;
import java.time.Duration;
import java.util.Properties;
import java.util.ResourceBundle.Control;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class PropertiesClass {

	@Test
	public void propertymethod() throws IOException
	{
		FileInputStream fis = new FileInputStream(new File("./Properties/Property.Properties.txt"));
		Properties prop = new Properties();
		prop.load(fis);
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(prop.getProperty("URl"));
		driver.findElement(By.partialLinkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys(prop.getProperty("Email"));
		driver.findElement(By.id("Password")).sendKeys(prop.getProperty("password"));
		driver.findElement(By.xpath("(//input[@type=\"submit\"])[2]")).click();
		//driver.close();
		
//		Actions act=new Actions(driver);
//		act.keyDown(Keys.CONTROL+"a").keyDown(Keys.CONTROL)
	}
	
}
