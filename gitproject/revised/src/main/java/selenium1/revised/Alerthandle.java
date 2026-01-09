package selenium1.revised;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Alerthandle {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://letcode.in/alert");
		Thread.sleep(3000);
		
		driver.findElement(By.id("accept")).click();
		Alert alert=driver.switchTo().alert();
		String text=alert.getText();
		System.out.println(text);
		alert.accept();
		Thread.sleep(3000);
		
		driver.findElement(By.id("confirm")).click();
		Alert alert1=driver.switchTo().alert();
		String text1=alert1.getText();
		System.out.println(text1);
		alert.dismiss();
		Thread.sleep(3000);
		
		driver.findElement(By.id("prompt")).click();
		Alert alert2=driver.switchTo().alert();
		alert2.sendKeys("hello world");
		Thread.sleep(3000);
		alert.accept();
	}

}
