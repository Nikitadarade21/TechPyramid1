package seleniumExample;

import java.io.File;
import java.io.IOException;
import java.util.logging.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenShotOfElement {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		//TakesScreenshot ts = (TakesScreenshot) driver;
		WebElement regi=driver.findElement(By.partialLinkText("Register"));
		File src= regi.getScreenshotAs(OutputType.FILE);
		File dest=new File("./Screenshot/regi.png");
		org.openqa.selenium.io.FileHandler.copy(src, dest);
		System.out.println("takes Screenshot succefully..");

	}

}
