package RestAssuredTesting.RestAssuredTesting;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import utilities.FileNameConstants;

public class patchAPIRequest {
	
	@Test
	public void patchRequest() throws IOException {
		
		String postAPIRequestBody = FileUtils.readFileToString(new File(FileNameConstants.POST_REQUEST_FILEPATH),"UTF-8");
		
		String patchAPIRequestBody = FileUtils.readFileToString(new File(FileNameConstants.PATCH_REQUEST_FILEPATH),"UTF-8");
		
		String tokenRequestBody = FileUtils.readFileToString(new File(FileNameConstants.Token_REQUEST_FILEPATH),"UTF-8");
		
		Response response = RestAssured 
			.given()
				.contentType(ContentType.JSON)
				.body(postAPIRequestBody)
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
					.body(tokenRequestBody)
					.baseUri("https://restful-booker.herokuapp.com/auth")
				.when()
					.post()
				.then()
					.statusCode(200)
				.extract()
					.response();
		String token = tokenResponse.path("token");
		//System.out.println(token);
		
		RestAssured
			.given()
				.contentType(ContentType.JSON)
				.header("Cookie","token="+token)
				.body(patchAPIRequestBody)			
				.baseUri("https://restful-booker.herokuapp.com/booking")
			.when()
				.patch("{bookingId}",bookingId)
			.then()
				.statusCode(200)
				.body("firstname", Matchers.equalTo("Charvi"));
		
	}

}
