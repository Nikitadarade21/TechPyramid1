package seleniumExample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsEx{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://text-compare.com/");
		Actions act = new Actions(driver);
		driver.findElement(By.id("inputText1")).sendKeys("hiee");
		//act.keyDown(null)
	}

}
