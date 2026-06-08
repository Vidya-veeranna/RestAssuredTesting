package RestAssuredTesting.RestAssuredTesting;

import static io.restassured.RestAssured.given;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import utilities.BaseTest;
import utilities.FileNameConstants;

public class putAPIRequest extends BaseTest {

	@Test
	public void putAPIWithFile() throws IOException {

		String postRequestbody = FileUtils.readFileToString(new File(FileNameConstants.POST_REQUEST_FILEPATH), "utf-8");
		String TokenRequestbody = FileUtils.readFileToString(new File(FileNameConstants.Token_REQUEST_FILEPATH),
				"utf-8");
		String putRequestbody = FileUtils.readFileToString(new File(FileNameConstants.PUT_REQUEST_FILEPATH), "utf-8");

		Response response = 
				given()
					.contentType(ContentType.JSON)
					.body(postRequestbody)
					.baseUri("https://restful-booker.herokuapp.com/booking")
				.when()
					.post()
				.then()
					.statusCode(200)
					.body("booking.totalprice", Matchers.equalTo(124))
				.extract()
					.response();

		Assert.assertEquals(response.path("booking.firstname"), "Vidya");
		int bookingId = response.path("bookingid");

		given()
			.contentType(ContentType.JSON)
			.pathParam("bookingID", bookingId)
		.when()
			.get("https://restful-booker.herokuapp.com/booking/{bookingID}")
		.then()
			.statusCode(200);
		
		Response tokenResponse = 
				given()
					.contentType(ContentType.JSON)
					.body(TokenRequestbody)
					.baseUri("https://restful-booker.herokuapp.com/auth")
				.when()
					.post()
				.then()
					.statusCode(200)
				.extract()
					.response();

		String token = tokenResponse.path("token");
		System.out.println(token);

		given()
			.contentType(ContentType.JSON)
				.header("Cookie","token="+token)
				.body(putRequestbody)
				.baseUri("https://restful-booker.herokuapp.com/booking")
			.when()
				.put("{bookingID}", bookingId)
			.then()
				.statusCode(200)
				.body("firstname", Matchers.equalTo("Vishwas"));

	}

}
