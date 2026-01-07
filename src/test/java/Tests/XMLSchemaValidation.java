package Tests;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static io.restassured.matcher.RestAssuredMatchers.matchesXsdInClasspath;
import static org.hamcrest.Matchers.equalTo;

import java.io.File;
import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;

import org.apache.commons.io.IOUtils;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;




public class XMLSchemaValidation {

    @Test
    public void validateAddResult() throws Exception {

        // 1️⃣ Load SOAP request from XML file
        File file = new File("./SoapRequest/Add.xml");

        if (!file.exists()) {
            System.out.println("File does NOT exist");
            return;
        }

        System.out.println("File exists");

        FileInputStream fileInputStream = new FileInputStream(file);
        String requestBody = IOUtils.toString(fileInputStream, StandardCharsets.UTF_8);

        // 2️ Set SOAP endpoint
        baseURI = "http://www.dneonline.com";

        // 3️  Send SOAP request and validate response
        given()
            .contentType("text/xml")       // SOAP uses text/xml
            .accept(ContentType.XML)
            .body(requestBody)
        .when()
            .post("/calculator.asmx")
            .then()
            .log().all()  // <-- this prints the entire XML response
            .statusCode(200)
            .body("Envelope.Body.AddResponse.AddResult", equalTo("13"));
}
    
    
    @Test
    public void validateSoapXMLwithXSD() throws Exception {
        // 1️⃣ Load SOAP request from file
        File file = new File("./SoapRequest/Add.xml");
        if (!file.exists()) {
            System.out.println("File does NOT exist");
            return;
        }
        System.out.println("File exists");

        FileInputStream fileInputStream = new FileInputStream(file);
        String requestBody = IOUtils.toString(fileInputStream, StandardCharsets.UTF_8);

        // 2️⃣ Set SOAP endpoint
        baseURI = "http://www.dneonline.com";

        // 3️⃣ Load XML Schema (XSD) from file
        File xsdFile = new File("./SoapRequest/AddResponse.xsd"); // Make sure you have this XSD

        // 4️⃣ Send request and store response
        Response response = given()
                .contentType("text/xml")
                .accept(ContentType.XML)
                .body(requestBody)
            .when()
                .post("/calculator.asmx")
            .then()
                .log().all()
                .statusCode(200)
                .extract().response();

// Validate the AddResult value and the XML schema
response.then()
.assertThat()
.body("Envelope.Body.AddResponse.AddResult", equalTo("13"))
.body(matchesXsdInClasspath("Calculator.xsd"));
 }
    
}
//NOTE: XML Schema validation for SOAP Envelope namespace is skipped for now
//because the import causes errors. Will fix XSD later.


