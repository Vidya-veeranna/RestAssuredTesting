package RestAssuredTesting.RestAssuredTesting;

import static io.restassured.RestAssured.given;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojos.Booking;
import pojos.Bookingdates;

public class PostAPISerialisationDeserialisation {

	@Test
	public void serialsationDeserialisation() {
		try {
			Bookingdates bookingdates = new Bookingdates("2026-09-03", "2026-09-03");
			Booking booking = new Booking("Vidya","V",124,true,"Nothing",bookingdates);
			
			ObjectMapper objMapper = new ObjectMapper();
			String requestBody = objMapper.writerWithDefaultPrettyPrinter().writeValueAsString(booking);
			
			System.out.println(requestBody);
			
			Booking bookingdetails = objMapper.readValue(requestBody,Booking.class);
			System.out.println(bookingdetails.getFirstname());
			System.out.println(bookingdetails.getBookingdates().getCheckin());
			
			Response response =
					given()
						.contentType(ContentType.JSON)
						.body(requestBody)
						.baseUri("https://restful-booker.herokuapp.com/booking")// .baseUri(uri)
					.when()
						.post()
					.then()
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
					.statusCode(200);
			
		}catch(Exception e){
			e.printStackTrace();
		}

	}

}
