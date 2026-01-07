package Tests;


import static io.restassured.RestAssured.given;
import org.testng.annotations.Test;
import java.util.HashMap;
import java.util.Map;

public class PutPatchDelete {

	// Use a product ID that exists (from a POST response)
    int productId = 1;

    @Test
    public void putProductTest() {
        // Full update body
        Map<String, Object> updatedProduct = new HashMap<>();
        updatedProduct.put("title", "Fully Updated Product");
        updatedProduct.put("price", 49.99);
        updatedProduct.put("description", "Updated with PUT method");
        updatedProduct.put("image", "https://i.pravatar.cc");
        updatedProduct.put("category", "electronics");

        given()
            .baseUri("https://fakestoreapi.com")
            .header("Content-Type", "application/json")
            .body(updatedProduct)
        .when()
            .put("/products/" + productId)
        .then()
            .statusCode(200)
            .log().all();
    }

    @Test
    public void patchProductTest() {
        // Partial update body
        Map<String, Object> partialUpdate = new HashMap<>();
        partialUpdate.put("price", 59.99); // only updating price

        given()
            .baseUri("https://fakestoreapi.com")
            .header("Content-Type", "application/json")
            .body(partialUpdate)
        .when()
            .patch("/products/" + productId)
        .then()
            .statusCode(200)
            .log().all();
    }

    @Test
    public void deleteProductTest() {
        given()
            .baseUri("https://fakestoreapi.com")
        .when()
            .delete("/products/" + productId)
        .then()
            .statusCode(200)
            .log().all();
    }
}
	

