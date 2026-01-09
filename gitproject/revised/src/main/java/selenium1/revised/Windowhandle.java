package selenium1.revised;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Windowhandle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tcs.com/careers");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		String windowhandler=driver.getWindowHandle();
		System.out.println("parent window: "+windowhandler);
	}

}
