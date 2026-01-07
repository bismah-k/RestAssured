 package Tests;
 
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

import static org.hamcrest.Matchers.*;


public class TestExamples {
	 
	
	@Test
	public void test_1() {
		Response response= RestAssured.get("https://dummy.restapiexample.com");
		
	
	System.out.println("Status Code: " + response.getStatusCode());
	System.out.println("Time of Response: " + response.getTime());
	
	System.out.println(response.getBody().asString());
	System.out.println(response.getStatusLine());
	System.out.println(response.getHeader("content-type"));
	
	// to eliminate 403 forbidden status code , cloudflare, so this is not a coe bug its an access issue Rest Assured sends a “bot-like” request by default — no browser headers, no cookies.
	//Cloudflare responds with 403 + HTML page, not JSON.
//This is not a code bug — it’s an access issue.

		//Response response =
		   // given()
		     //   .baseUri("https://reqres.in")
		     //   .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/130.0.0.0 Safari/537.36")
		       // .header("Accept", "application/json")
		    //.when()
		      //  .get("/api/users?page=2")
		  //  .then()
		      //  .statusCode(200)
		      //  .extract().response();
	
	int statusCode = response.getStatusCode();
	Assert.assertEquals(statusCode, 200);

		System.out.println("Status Code: " + response.getStatusCode());
		System.out.println(response.asPrettyString());

	
	}
	
	
	@Test
	public void test_2() {
		
		baseURI= "https://dummy.restapiexample.com" ;
		given().
		get("/api/v1/employees").
		then().
		statusCode(200).body("data[1].id",equalTo(2))
		.log().all();//checking on the second id as in second position on data array 
		// now you need the json path id to the data position 2, get the json path finder on chrome
		//if you need the complete response you can do log all response
	}

}
