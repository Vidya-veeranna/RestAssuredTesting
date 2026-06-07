package RestAssuredTesting.RestAssuredTesting;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.ExtractableResponse;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class GetRequest {
    
    @Test
    public void getBookingIds() {
        Response response = 
        given()
        	.contentType(ContentType.JSON)
        .when()
            .get("https://restful-booker.herokuapp.com/booking")
        .then()
            .statusCode(200)
            .contentType("application/json; charset=utf-8")
        .extract().response();
        Assert.assertTrue(response.getBody().asString().contains("bookingid"));
        
    }

}