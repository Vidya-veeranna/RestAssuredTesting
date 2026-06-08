package RestAssuredTesting.RestAssuredTesting;

import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import net.minidev.json.JSONObject;
import utilities.BaseTest;

public class postAPIRequest extends BaseTest{
	
	@Test
	public void createBooking(){
		
		//This is class level log
		//RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
		
		JSONObject booking = new JSONObject();
		JSONObject bookingDates = new JSONObject();
		
		booking.put("firstname", "Vidya");
		booking.put("lastname", "V");
		booking.put("totalprice", 124);
		booking.put("depositpaid", false);
		booking.put("additionalneeds", "nothing");
		booking.put("bookingdates", bookingDates);
		
		bookingDates.put("checkin", "2026-09-03");
		bookingDates.put("checkout", "2026-09-04");
		
		Response response =
			given()
				//.log().all()
				.contentType(ContentType.JSON)
				.body(booking.toString())
				.baseUri("https://restful-booker.herokuapp.com/booking")// .baseUri(uri)
			.when()
				.post()
			.then()
				//.log().all() //.log.ifValidationFails() // this is request level log
				.statusCode(200)
				.body("booking.totalprice",Matchers.equalTo(124))
			.extract().response();
		
		int bookingId = response.path("bookingid");
		
		given()
			.contentType(ContentType.JSON)
			.pathParam("bookingID", bookingId)
		.when()
			.get("https://restful-booker.herokuapp.com/booking/{bookingID}")
		.then()
			.statusCode(200)
			.body("firstname",Matchers.equalTo("Vidya"));
				
		
	}

}
