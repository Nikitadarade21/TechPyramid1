package ExlporeURL;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoQspider {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/ui/frames/multiple?sublist=2");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		WebElement iframe1=driver.findElement(By.xpath("(//iframe[contains(@class,'w-full h-96')])[1]"));
		driver.switchTo().frame(iframe1);
		
		driver.findElement(By.id("email")).sendKeys("Admin@gmail.com");
		driver.findElement(By.id("password")).sendKeys("Admin@1234");
		driver.findElement(By.id("confirm-password")).sendKeys("Admin@1234");
		driver.findElement(By.xpath("//button[text()='Sign Up']")).click();
		
		System.out.println("SignIn successfull..");
		
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		WebElement iframe2=driver.findElement(By.xpath("(//iframe[contains(@class,'w-full h-96')])[2]"));
		
		driver.switchTo().frame(iframe2);
		Thread.sleep(2000);
		driver.findElement(By.id("username")).sendKeys("SuperAdmin@gmail.com");
		driver.findElement(By.id("password")).sendKeys("SuperAdmin@1234");
		driver.findElement(By.id("submitButton")).click();
		
		System.out.println("Login Succefully..");
		driver.close();
		
		
	}

}
