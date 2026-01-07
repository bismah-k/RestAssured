package Tests;

import static io.restassured.RestAssured.*;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

import org.testng.annotations.Test;

public class ValidateJSONSchema {

    @Test
    public void validateEmployeeSchema() {
        baseURI = "https://dummy.restapiexample.com";

        given()
        .when()
            .get("/api/v1/employees")
        .then()
            .statusCode(200)
            .assertThat()
            .body(matchesJsonSchemaInClasspath("schema.json")); // must match file in src/test/resources
    }
}


//Now this is different from the schema error — your build and JSON schema setup are fine. This is a HTTP 429 “Too Many Requests” error from the API itself.

//https://dummy.restapiexample.com/api/v1/employees limits the number of requests you can make in a short time.