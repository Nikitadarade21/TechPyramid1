package ExlporeURL;

import java.awt.Desktop.Action;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Hyrtutorials {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
	Actions act= new Actions(driver);
		
		driver.findElement(By.id("newWindowBtn")).click();
		
		String Title=driver.getTitle();
		System.out.println(Title);
		
		String par_id=driver.getWindowHandle();
		
		Set<String>child=driver.getWindowHandles();
		for (String str : child) {
			if(!par_id.equals(str))
			{
				driver.switchTo().window(str);
				driver.manage().window().maximize();
				Thread.sleep(3000);
				
				driver.findElement(By.id("firstName")).sendKeys("Nik");
				driver.findElement(By.id("lastName")).sendKeys("Darade");
				driver.findElement(By.id("femalerb")).click();
				driver.findElement(By.id("englishchbx")).click();
				driver.findElement(By.id("hindichbx")).click();
				driver.findElement(By.id("email")).sendKeys("nikitadarade21@gmail.com");
				driver.findElement(By.id("password")).sendKeys("Advika@123");
				driver.findElement(By.id("registerbtn")).click();
				
				driver.switchTo().window(par_id);
			}
	}
	
//		//driver.close();

	}

}
