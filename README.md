1. Prerequisites
Before starting REST Assured, you need the following:

Install Java JDK
Download and install Java JDK
Set JAVA_HOME
Verify installation:

java -version 
Install an IDE
You can use any IDE, but Eclipse is used in this guide.

New versions of Eclipse already come with Maven built-in, so you do not need to install Maven separately.
2. Create a Maven Project in Eclipse
Steps:
Open Eclipse
Go to:
Select default workspace
Choose archetype:
Provide:
Click Finish

Your Maven project is now created.

3. Add REST Assured Dependencies
Open pom.xml
Go to Maven Central Repository
Search for Rest Assured
Copy the latest dependency and paste it inside <dependencies>

Common issue:
Sometimes Eclipse does not recognize HTTPS schemas and throws errors.

✅ Fix:

Change https to http in the schema
Or update Maven project
Or (yes 😄) get help from AI

4. Add TestNG Framework
REST Assured needs a testing framework.

Steps:
Go to:
Add TestNG plugin URL from:
Click Next → Next
Select TestNG
Install and restart Eclipse

Verify installation:
Help → About Eclipse → Installation Details 
You should see TestNG listed.

5. Create Your First Test Class
Create Package:
src/test/java → Right Click → New → Package 
Name it:

tests 
Create Class:
Right Click → New → Class 
Name:

TestExamples 
Make it public
Uncheck main method

6. Your First GET API Test
Use a fake API for practice:

reqres.in
dummy.restapiexample.com

Basic GET Example
@Test
public void test_1() {
    RestAssured.get("https://reqres.in/api/users?page=2");
} 
7. Handling 403 Forbidden (Cloudflare Issue)
Sometimes you get:

403 Forbidden 
Why?
Cloudflare blocks bot-like requests
REST Assured sends minimal headers
Browser works because it sends full headers

Fix:
Send browser-like headers OR Use another testing API like:

https://dummy.restapiexample.com 
8. Why Assertions Are Important
Without assertions:

Test will always pass
Even if API returns 500 error

Assertions help you:

Verify correctness ✅
Catch regressions ⚠️
Validate business rules 💼
Enable CI/CD automation 🛠

9. Using Rest Assured Proper Syntax (given–when–then)
Import static libraries:

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*; 
GET with Assertions
@Test
public void test_2() {

    baseURI = "https://dummy.restapiexample.com";

    given()
        .get("/api/v1/employees")
    .then()
        .statusCode(200)
        .body("data[1].id", equalTo(2))
        .log().all();
} 
10. Validating Multiple Values
@Test
public void testGet() {

    baseURI = "https://dummy.restapiexample.com";

    given()
        .get("/api/v1/employees")
    .then()
        .statusCode(200)
        .body("data[2].employee_name", equalTo("Garrett Winters"))
        .body("data.employee_name",
              hasItems("Garrett Winters", "Ashton Cox"));
} 
11. POST Request (Create)
For POST, we must send JSON data.

Add Gson Dependency
Search Gson in Maven Central and add it.

POST Using HashMap
@Test
public void createProductUsingHashMap() {

    Map<String, Object> product = new HashMap<>();
    product.put("title", "New Product");
    product.put("price", 99.99);
    product.put("description", "API automation test product");
    product.put("image", "https://i.pravatar.cc");
    product.put("category", "electronics");

    given()
        .baseUri("https://fakestoreapi.com")
        .header("Content-Type", "application/json")
        .body(product)
    .when()
        .post("/products")
    .then()
        .statusCode(201)
        .log().all();
} 
12. PUT, PATCH, DELETE Methods
public class PutPatchDelete {

    int productId = 1;

    @Test
    public void putProductTest() {
        Map<String, Object> updatedProduct = new HashMap<>();
        updatedProduct.put("title", "Fully Updated Product");
        updatedProduct.put("price", 49.99);

        given()
            .baseUri("https://fakestoreapi.com")
            .body(updatedProduct)
        .when()
            .put("/products/" + productId)
        .then()
            .statusCode(200);
    }

    @Test
    public void patchProductTest() {
        Map<String, Object> partialUpdate = new HashMap<>();
        partialUpdate.put("price", 59.99);

        given()
            .baseUri("https://fakestoreapi.com")
            .body(partialUpdate)
        .when()
            .patch("/products/" + productId)
        .then()
            .statusCode(200);
    }

    @Test
    public void deleteProductTest() {
        given()
            .baseUri("https://fakestoreapi.com")
        .when()
            .delete("/products/" + productId)
        .then()
            .statusCode(200);
    }
} 
13. Create Your Own Local REST API (JSON Server)
Step 1: Install Node.js
Step 2: Install JSON Server
npm install -g json-server@0.17.4 
Step 3: Start Server
json-server --watch db.json 
Server runs at:

http://localhost:3000 
14. Create Dummy Data (db.json)
{
  "users": [
    {
      "firstName": "Dummy",
      "lastName": "User",
      "subjectId": "1",
      "ID": "1"
    }
  ]
} 
Access:

http://localhost:3000/users 
15. Test Local API with REST Assured
@Test
public void get() {
    baseURI = "http://localhost:3000";

    given()
        .get("/users")
    .then()
        .statusCode(200)
        .log().all();
} 
16. JSON Schema Validation
Steps:
Get API response:

https://dummy.restapiexample.com/api/v1/employees 
Convert JSON → Schema using:

https://www.liquid-technologies.com/online-json-to-schema-converter 
Save schema as:

schema.json 
Place it in:

src/main/resources 
Add json-schema-validator dependency

Code:
@Test
public void validateEmployeeSchema() {

    baseURI = "https://dummy.restapiexample.com";

    given()
        .get("/api/v1/employees")
    .then()
        .statusCode(200)
        .body(matchesJsonSchemaInClasspath("schema.json"));
} 
17. SOAP API Testing
SOAP Service:
http://www.dneonline.com/calculator.asmx 
Create SOAP Request File (Add.xml)
SOAP APIs are different from REST APIs because they work with XML and follow a strict WSDL contract.

We will validate a SOAP XML request and response using REST Assured.

Step 1: Create a new class
Create another class and name it:

SoapXmlRequest 
This class will be responsible for handling SOAP XML requests.

Step 2: Identify the SOAP Web Service
We are using a sample Calculator SOAP Web Service:

http://www.dneonline.com/calculator.asmx 
Open this URL in the browser
Click on Service Description
You will see the WSDL (Web Services Description Language)
The WSDL defines:

Step 3: Get the SOAP Request Body
From the WSDL, locate the Add operation request.

The SOAP request for Add looks like this:

<?xml version="1.0" encoding="utf-8"?>
<soap:Envelope xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
               xmlns:xsd="http://www.w3.org/2001/XMLSchema"
               xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
  <soap:Body>
    <Add xmlns="http://tempuri.org/">
      <intA>int</intA>
      <intB>int</intB>
    </Add>
  </soap:Body>
</soap:Envelope> 
Why NOT write XML directly inside body()?
You can write this XML directly inside .body(), but this is NOT a good approach because:

XML becomes hard to manage
Large SOAP requests reduce readability
If the project moves, the request may not move with it
Not reusable

Best Practice: Use an external XML file
✅ Create an XML file instead
Create a folder under your project:
Inside that folder, create a file:
Paste the SOAP request XML inside Add.xml

📌 Advantage: Wherever the project goes, the SOAP request file goes with it.

Project Structure Example
ProjectName
 ├── src/test/java
 │    └── Tests
 │         └── SOAPXMLRequest.java
 ├── SoapRequest
 │    └── Add.xml 
Step 4: Read XML File in Java
We will:

Read the XML file
Convert it into a String
Pass it as the request body

Complete Code: SOAP XML Validation
package Tests;

import static io.restassured.RestAssured.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.apache.commons.io.IOUtils;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class SOAPXMLRequest {

    @Test
    public void validateSoapXML() throws IOException {

        // 1️⃣ Read SOAP XML file
        File file = new File("./SoapRequest/Add.xml");

        if (!file.exists()) {
            System.out.println("File does NOT exist");
            return;
        }

        System.out.println("File exists");

        FileInputStream fileInputStream = new FileInputStream(file);
        String requestBody = IOUtils.toString(fileInputStream, StandardCharsets.UTF_8);

        // 2️⃣ Base URI (SOAP endpoint, NOT the XML)
        baseURI = "http://www.dneonline.com";

        // 3️⃣ SOAP Request
        given()
            .contentType("text/xml")
            .accept(ContentType.XML)
            .body(requestBody)
        .when()
            .post("/calculator.asmx")
        .then()
            .statusCode(200)
            .log().all();
    }
} 
Explanation of Key Points
🔹 text/xml
SOAP APIs must use:

Content-Type: text/xml 
🔹 baseURI
We set only the host here:

http://www.dneonline.com 
The endpoint is added in .post().

🔹 .post("/calculator.asmx")
This is the SOAP endpoint that accepts SOAP requests.

🔹 Status Code Validation
.statusCode(200) 
Ensures the SOAP request is processed successfully.

🔹 .log().all()
Prints:

Request
Response
SOAP XML response body

Useful for schema and response validation.

What You Have Achieved
✅ SOAP request sent using external XML ✅ Clean and reusable framework ✅ Proper SOAP headers ✅ Response validation ✅ Industry-standard approach 

18. SOAP XML Request Code
@Test
public void validateSoapXML() throws IOException {

    File file = new File("./SoapRequest/Add.xml");
    FileInputStream fis = new FileInputStream(file);
    String requestBody = IOUtils.toString(fis, StandardCharsets.UTF_8);

    baseURI = "http://www.dneonline.com";

    given()
        .contentType("text/xml")
        .body(requestBody)
    .when()
        .post("/calculator.asmx")
    .then()
        .statusCode(200)
        .log().all();
} 
19. Validate SOAP XML Response Using XPath
Use:

https://www.freeformatter.com/xpath-tester.html 
XPath:

//*:AddResult/text() 
* → any namespace
text() → integer value

20. SOAP XSD Schema Validation
Generate XSD from SOAP XML
Place XSD in:

src/main/resources 
Important:
XSD root must match:

soap:Envelope 
Otherwise validation fails.

21. SOAP XSD Validation Code
response.then()
    .body("Envelope.Body.AddResponse.AddResult", equalTo("13"))
    .body(matchesXsdInClasspath("Calculator.xsd")); 
Final Note
This guide:

Covers REST + SOAP
Uses real APIs + local APIs
Explains why, not just how
Is CI/CD ready
Uses best practices

You now have end-to-end API automation knowledge.
