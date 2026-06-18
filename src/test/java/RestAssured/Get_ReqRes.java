package RestAssured;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.given;

public class Get_ReqRes {
	@Test
	public void getUser() {
		RestAssured.baseURI="https://reqres.in/";
		given().relaxedHTTPSValidation().header("x-api-key", "reqres_9961991ed19a4df988537bfff3234a23").when().get("/api/users?page=2").then().statusCode(200);
	}
}