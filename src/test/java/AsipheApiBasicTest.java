import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.any;
import static org.hamcrest.Matchers.equalTo;

public class AsipheApiBasicTest {

    String baseUrl = "https://www.ndosiautomation.co.za/APIDEV";
    String authToken;
    String testimonialId;

    @Test()
    public void loginTest(){

        String path = "/login";
        String payloads = "{\n" +
                "  \"email\": \"asiphe@gmail.com\",\n" +
                "  \"password\": \"@123456789\"\n" +
                "}";
        Response response = (Response) RestAssured.given()
                .baseUri(baseUrl)
                .basePath(path)
                .contentType(ContentType.JSON)
                .body(payloads)
                .log().all()
                .post().prettyPeek();

        authToken = response.jsonPath().getString("data.token");
        int responseCode = response.getStatusCode();

       assert  responseCode == 200 :"Expected response code 200 but got" + responseCode;
        System.out.println("Response Code" +responseCode);
        System.out.println("Auto Token"+authToken);


    }
    @Test(dependsOnMethods = "loginTest")
    public  void getProfile(){
        String path = "/profile";
        System.out.println("Auto Token"+authToken);
        RestAssured.given()
                .baseUri(baseUrl)
                .basePath(path)
                .header("Authorization", "Bearer "+ authToken)
//                .log().all()
                .when()
                .get()
                .then()
                .statusCode(200)
                .log().all();

//                .extract().response();


//                .when()
//                .get()
//                .then()
//                .statusCode(200)
//                .log().all();





    }
    @Test (dependsOnMethods = "loginTest")
    public void createTestimonial(){
        String path = "/testimonials";
        String payloads ="{\n" +
                "  \"title\": \"Best Bootcamp ever\",\n" +
                "  \"content\": \"Best Automation Bootcamp\",\n" +
                "  \"rating\": 5,\n" +
                "  \"isPublic\": true\n" +
                "}";
        Response response = RestAssured.given()
                .baseUri(baseUrl)
                .basePath(path)
                .contentType(ContentType.JSON)
                .header("Authorization","Bearer "+ authToken)
                .body(payloads)
                .when()
                .log().all()
                .post().prettyPeek();
        testimonialId = response.jsonPath().getString("data.Id");
        System.out.println("Testimonial Id" +testimonialId);

    }
    @Test (dependsOnMethods = "createTestimonial")
    public void getTestimonial() {
        String path = "/testimonials";

        RestAssured.given()
                .baseUri(baseUrl)
                .basePath(path)
                .header("Authorization","Bearer " + authToken)
                .when()
                .get()
                .then()
                .statusCode(200)
                .log().all();

    }

    @Test (dependsOnMethods = "createTestimonial")
    public void UpdateTestimonial() {
        String path = "/testimonials";
        String payloads = "{\n" +
                "  \"title\": \"Updated Title\",\n" +
                "  \"content\": \"Updated testimonial content\",\n" +
                "  \"rating\": 5\n" +
                "}";
        RestAssured.given()
                .baseUri(baseUrl)
                .basePath(path + "/" + testimonialId)
                .header("Authorization","Bearer "+ authToken)
                .body(payloads)
                .when()
                .put()
                .then()
                .statusCode(200)
                .body("data.Title" ,equalTo("Updated Title"))
                .log().all();

    }
    @Test (dependsOnMethods = "UpdateTestimonial")
    public void DeleteTestimonial() {
        String path = "/testimonials";

        RestAssured.given()
                .baseUri(baseUrl)
                .basePath(path + "/" + testimonialId)
                .contentType(ContentType.JSON)
                .header("Authorization","Bearer "+ authToken)
                .when()
                .delete()
                .then()
                .statusCode(200)
                .log().all();

    }



}

//        System.out.println(authToken);

//        RestAssured.given()
//                .baseUri(baseUrl)
//                .basePath(path)
//                .contentType(ContentType.JSON)
//                .body(payloads)
//                .post()
//                .then()
//                .statusCode(200)
//                .body("data.user.role",equalTo("user"))
//                .log().all();
