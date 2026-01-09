package selenium1.revised;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Capability {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
ChromeDriver driver=new ChromeDriver();
Capabilities Capabilities=((Capabilities)driver.getCapabilities());
System.out.println(Capabilities.getBrowserName());
System.out.println(Capabilities.getBrowserVersion());

System.getProperties().list(System.out);
System.out.println("os name" +System.getProperty("os.name"));
System.out.println("java version" +System.getProperty("java.vesion"));
System.out.println("os version" +System.getProperty("os.version"));
	}

}
