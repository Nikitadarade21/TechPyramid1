package ExlporeURL;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HyrtutorialsMultiWindow {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Thread.sleep(2000);
		driver.findElement(By.id("newWindowsBtn")).click();
		
		String par_id=driver.getWindowHandle();
		System.out.println("Parent id is:"+par_id);
		
		Set<String> child=driver.getWindowHandles();
		for (String str : child) {
			driver.switchTo().window(str);
			String CurrUrl=driver.getCurrentUrl();
			System.out.println(CurrUrl+" :Url of child window's");
			if(CurrUrl.contains("https://www.hyrtutorials.com/p/basic-controls.html"))
			{
			
				driver.manage().window().maximize();
				System.out.println("switched");
				driver.findElement(By.id("firstName")).sendKeys("Niki");
				driver.findElement(By.id("lastName")).sendKeys("Darade");
				driver.findElement(By.id("femalerb")).click();
				driver.findElement(By.id("englishchbx")).click();
				driver.findElement(By.id("hindichbx")).click();
				driver.findElement(By.id("email")).sendKeys("nikitadarade21@gmail.com");
				driver.findElement(By.id("password")).sendKeys("Advika@123");
				driver.findElement(By.id("registerbtn")).click();
			
				driver.switchTo().window(par_id);
				driver.close();
				
				System.out.println("parent window closed..");
			}
			
			      driver.switchTo().window(str);
			    String  currenturl=driver.getCurrentUrl();
			    String CurrentTitle=driver.getTitle();
			    System.out.println(currenturl+", current url"+",current title is:"+CurrentTitle);
				 if(currenturl.contains("https://www.hyrtutorials.com/p/add-padding-to-containers.html"))
				{	
					driver.close();
					System.out.println("Child2 closed..");
				}
				
			}
		}
	}	 

	


