package new_project.selenium;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import com.google.common.io.Files;

import io.github.bonigarcia.wdm.WebDriverManager;

public class screen {

	public static void main(String[] args) throws IOException 
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/selenium/practice/login.php");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration .ofSeconds(20));
		
		TakesScreenshot ts=(TakesScreenshot)driver;
//TAKING SCREENSHOT WHOLE WEBPAGE		
/*		File source=ts.getScreenshotAs(OutputType.FILE);
		File destination=new File("C:\\Users\\user\\eclipse-workspace\\sat\\src\\mental\\screenshots\\demopage.png");
		FileHandler.copy(source, destination);
		System.out.println("Screenshot is done");
*/	
//TAKING SCREENSHOT PARTICULAR AREA
/*		WebElement place=driver.findElement(By.xpath("//img[@class='logoClass']"));
		File source2=place.getScreenshotAs(OutputType.FILE);
		File destination2=new File("C:\\Users\\user\\eclipse-workspace\\sat\\src\\mental\\screenshots\\demopagelogo.png");
		FileHandler.copy(source2, destination2);
		System.out.println("Screenshot is done");
*/
//TAKING SCREENSHOT AUTOMATICALLY GIVEN NAME TO THE FILE
		File souce3=ts.getScreenshotAs(OutputType.FILE);
		File destination3=new File("C:\\Users\\user\\eclipse-workspace\\sat\\src\\mental\\screenshots_"+System.currentTimeMillis()+".png");
		FileHandler.copy(souce3, destination3);
		System.out.println("Screenshot is done");
		/*		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		WebElement search=driver.findElement(By.xpath("//h2[normalize-space()='Alerts & Popups']"));
		js.executeScript("arguments[0].scrollIntoView(true);",search);
		
//TAKING SCREENSHOT 
		TakesScreenshot ts=(TakesScreenshot)driver;
		WebElement alert=driver.findElement(By.xpath("//button[@id='alertBtn']"));
		File source=alert.getScreenshotAs(OutputType.FILE);
		File destination=new File("C:\\Users\\user\\eclipse-workspace\\sat\\src\\mental\\screenshots_"+System.currentTimeMillis()+".png");
		FileHandler.copy(source, destination);
		System.out.println("Screenshot is done");
*/		
		
	}

}
