package RestAssuredTesting.RestAssuredTesting;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import utilities.FileNameConstants;

public class deleteAPIRequest {
	@Test
	public void deleteAPIdata() throws IOException {

		String postRequestbody = FileUtils.readFileToString(new File(FileNameConstants.POST_REQUEST_FILEPATH), "utf-8");
		String tokenRequestbody = FileUtils.readFileToString(new File(FileNameConstants.Token_REQUEST_FILEPATH),
				"utf-8");
	
		Response response = RestAssured 
				.given()
					.contentType(ContentType.JSON)
					.body(postRequestbody)
					.baseUri("https://restful-booker.herokuapp.com/booking")
				.when()
					.post()
				.then()
					.statusCode(200)
				.extract()
					.response();
			
			int bookingId = response.path("bookingid");
			
			Response tokenResponse = RestAssured
					.given()
						.contentType(ContentType.JSON)
						.body(tokenRequestbody)
						.baseUri("https://restful-booker.herokuapp.com/auth")
					.when()
						.post()
					.then()
						.statusCode(200)
					.extract()
						.response();
			String token = tokenResponse.path("token");
		
		RestAssured
			.given()
				.contentType(ContentType.JSON)
				.header("Cookie","token="+token)
				.baseUri("https://restful-booker.herokuapp.com/booking")
			.when()
				.delete("{bookingID}",bookingId)
			.then()
				.statusCode(201);

	}

}
