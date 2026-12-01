package new_project.selenium;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;       //MULTIPLE FRAMES
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
public class alertscreen {
	public static void main(String[] args) throws IOException 
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Frames.html#google_vignette");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration .ofSeconds(20));
//CLICK THE IFRAME BUTTON		
		WebElement element=driver.findElement(By.xpath("//a[normalize-space()='Iframe with in an Iframe']"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();",element);
		js.executeScript("window.scrollBy(0,400)");
	    System.out.println("clicking the iframe button");
//SWITCH TO PARENT FRAME	    
		WebElement parent=driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']"));
		driver.switchTo().frame(parent);
		System.out.println("Switching into parent frame");
//SWITCH TO CHILD FRAME
		WebElement child=driver.findElement(By.xpath("//iframe[@src='SingleFrame.html']"));
	    driver.switchTo().frame(child);
		System.out.println("Switching into child frame");
//ENTER TEXT IN THE TEXTBOX
	    WebElement ele=driver.findElement(By.tagName("input"));
		ele.click();
		ele.sendKeys("HAI HELLO");
		System.out.println("Enter the text successfully in the child frame");
		driver.switchTo().defaultContent(); 		
	}
}
