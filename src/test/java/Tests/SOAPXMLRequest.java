package Tests;

import static io.restassured.RestAssured.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.apache.commons.io.IOUtils;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;



public class SOAPXMLRequest {

    @Test
    public void validateSoapXML() throws IOException {

        // 1️⃣ Read SOAP XML file
        File file = new File("./SoapRequest/Add.xml");

        if (!file.exists()) {
            System.out.println("File does NOT exist");
            return;
        }

        System.out.println(" File exists");

        FileInputStream fileInputStream = new FileInputStream(file);
        String requestBody = IOUtils.toString(fileInputStream, StandardCharsets.UTF_8);

        // 2️ Base URI (SOAP endpoint, NOT XML)
        baseURI = "http://www.dneonline.com";

        // 3️ SOAP Request
        given()
        .contentType("text/xml")
        .accept(ContentType.XML)
        .body(requestBody)
    .when()
        .post("/calculator.asmx")
        .then()
        .statusCode(200)
        .body("Envelope.Body.AddResponse.AddResult", equalTo("13"));
}
}
// Hamcrest’s hasXPath() does NOT support wildcard namespaces (*:).
