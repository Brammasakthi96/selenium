package new_project.webdriver;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;                        //WEB TABLES
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
public class webtables {
	public static void main(String[] args) 
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-table/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration .ofSeconds(20));
		JavascriptExecutor js=(JavascriptExecutor)driver;
//SCROLL
		WebElement sort=driver.findElement(By.xpath("//label[normalize-space()='Sort by:']"));
		js.executeScript("arguments[0].scrollIntoView(true);",sort);
//HEADER FILE OF NAME	
		WebElement table=driver.findElement(By.xpath("//table[@id='courses_table']"));
		List<WebElement> header=table.findElements(By.tagName("th"));
		for(WebElement header1:header)
		{
			String text=header1.getText();
			System.out.println("HEADER: "+text);
		}
//PRINTING DATAS ROW WISE
		List<WebElement> data=table.findElements(By.tagName("tr"));
		for(WebElement data1:data)
		{
			String text=data1.getText();
			System.out.println("DATA: "+text);
		}
//COUNT OF TABLE
		List<WebElement>columns=table.findElements(By.tagName("td"));
		for(WebElement columns1:columns)
		{
			String text=columns1.getText();
		}
		System.out.println("NUMBER OF ENTERIES: "+columns.size());
	}
}
