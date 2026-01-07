package Tests;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

import static org.hamcrest.Matchers.*;

import org.json.JSONObject;



public class MyLocalAPI {
	
	
	@Test
	public void get() {
	baseURI= "http://localhost:3000" ;
	given().
	get("/users").
	then().statusCode(200)
	.log().all();
}

		
		@Test
	    public void postUserWithJSON() {

	        // Create JSON object
	        JSONObject request = new JSONObject();
	        request.put("firstName", "Keyleigh");
	        request.put("lastName", "Parker");
	        request.put("subjectId", 1); // must be a number, not string

	        baseURI = "http://localhost:3000";

	        given()
	            .contentType(ContentType.JSON)
	            .accept(ContentType.JSON)
	            .body(request.toString()) // important: use .toString()
	        .when()
	            .post("/users")
	        .then()
	            .statusCode(201)
	            .body("firstName", equalTo("Keyleigh"))
	            .body("lastName", equalTo("Parker"))
	            .body("subjectId", equalTo(1))
	            .log().all();
	    }
		
		@Test
	    public void patchUserLastName() {

	        // JSON object with only the field to update
	        JSONObject request = new JSONObject();
	        request.put("lastName", "Anderson"); // new last name

	        baseURI = "http://localhost:3000";

	        // Assume we are updating user with id = 1
	        given()
	            .contentType(ContentType.JSON)
	            .accept(ContentType.JSON)
	            .body(request.toString())
	        .when()
	            .patch("/users/2") // PATCH endpoint for user id 1
	        .then()
	            .statusCode(200)
	            .body("lastName", equalTo("Anderson"))
	            .log().all();
	    }
		
		
		@Test
	    public void deleteThirdUser() {

	        baseURI = "http://localhost:3000";

	        // Assuming the 3rd user has id = 3
	        given()
	            .contentType(ContentType.JSON)
	        .when()
	            .delete("/users/3") // DELETE endpoint for user with id 3
	        .then()
	            .statusCode(200) // json-server returns 200 on successful delete
	            .log().all();
	    }
		
		@Test
		public void deleteDuplicateKeyleighParker() {
		    baseURI = "http://localhost:3000";

		    // Delete duplicate IDs or redundant data
		    given().delete("/users/4").then().statusCode(200);
		    given().delete("/users/5").then().statusCode(200);
		}
	}


		
		


	


