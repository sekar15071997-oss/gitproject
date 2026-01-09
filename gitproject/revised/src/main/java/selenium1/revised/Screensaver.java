package selenium1.revised;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Screensaver {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tcs.com/careers");
		
		File firstscreen=driver.getScreenshotAs(OutputType.FILE);
		File photo=new File("./tcs/screen.jpg");
		FileHandler.copy(firstscreen, photo);
		
	}

}
