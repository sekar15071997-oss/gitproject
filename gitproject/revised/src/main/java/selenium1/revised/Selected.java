package selenium1.revised;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Selected {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
ChromeDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://www.amazon.in/");
Thread.sleep(3000);

WebElement things=driver.findElement(By.id("searchDropdownBox"));
things.click();
Thread.sleep(3000);
Select aselect=new Select(things);
things.click();
aselect.selectByIndex(20);
things.click();
Thread.sleep(3000);
things.submit();
	}

}
