package base;

import java.io.FileInputStream;
import java.util.Properties;
import org.testng.annotations.BeforeClass;
import io.restassured.RestAssured;

public class BaseTest {
	@BeforeClass
	public void setUp() {
		try {
			Properties prop = new Properties();
			FileInputStream fis =  new FileInputStream("src/test/resources/config.properties");
			prop.load(fis);
			
			RestAssured.baseURI= prop.getProperty("baseURI");
		}
		
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
}
