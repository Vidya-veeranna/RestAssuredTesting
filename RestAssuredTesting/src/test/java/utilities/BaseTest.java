package utilities;

import org.testng.annotations.BeforeMethod;

import io.restassured.RestAssured;

public class BaseTest {
	
	@BeforeMethod
	public void setup() {
		RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
	}

}
