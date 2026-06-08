package RestAssuredTesting.RestAssuredTesting;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import utilities.FileNameConstants;

public class postRequestFile {
	
	@Test
	public void postAPIWithFile() throws IOException {
		
		String requestbody = FileUtils.readFileToString(new File(FileNameConstants.POST_REQUEST_FILEPATH),"utf-8");
		
		RestAssured
			.given()
				.contentType(ContentType.JSON)
				.body(requestbody)
			.when()
				.post("https://restful-booker.herokuapp.com/booking")
			.then()
				.statusCode(200);
		
	}

}
