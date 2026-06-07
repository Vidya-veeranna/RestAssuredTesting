package RestAssuredTesting.RestAssuredTesting;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import net.minidev.json.JSONObject;

public class PostRequest {
	
	@Test
	public void createBooking(){
		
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
		
			given()
				.log().all()
				.contentType(ContentType.JSON)
				.body(booking.toString())
				.baseUri("https://restful-booker.herokuapp.com/booking")// .baseUri(uri)
			.when()
				.post()
			.then()
				.log().all() //.log.ifValidationFails()
				.statusCode(200)
				.body("booking.totalprice",Matchers.equalTo(124));
				
		
	}

}
