package Tests;
import org.testng.annotations.*;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import java.util.HashMap;
import java.util.Map;
import org.testng.annotations.Test;
import com.fasterxml.jackson.databind.ObjectMapper;


public class GetandPostExamples {
	
	@Test
	public void testGet() {
		
baseURI= "https://fakestoreapi.com/" ;
		
		given().
			get("/products/1").
			then().statusCode(200);
			//.body("data[2].employee_name", equalTo("Garrett Winters")).
			//("data.employee_name", hasItems("Garrett Winters","Ashton Cox"));

		
		}


@Test
public void createProductUsingHashMap() {

    // Create request body using HashMap
    Map<String, Object> product = new HashMap<>();
    product.put("title", "New Product");
    product.put("price", 99.99);
    product.put("description", "API automation test product");
    product.put("image", "https://i.pravatar.cc");
    product.put("category", "electronics");

    // POST request
    given()
        .baseUri("https://fakestoreapi.com")
        .header("Content-Type", "application/json")
        .body(product)  // Rest Assured converts Map to JSON
    .when()
        .post("/products")
    .then()
        .statusCode(201) // status code will always be 201 for creation
        .log().all(); // Prints response
    
    
}
}





