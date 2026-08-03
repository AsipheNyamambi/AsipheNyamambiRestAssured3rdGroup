package basicTests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static commons.Paths.BASEURL;
import static io.restassured.RestAssured.given;
public class UserLoginTest {

    String userToken;

    @Test
    public void testUserLogin(){
        String loginPath = "/APIDEV/login";
        String userLoginPayload = "{\n" +
                "  \"email\": \"asiphe@gmail.com\",\n" +
                "  \"password\": \"@123456789\"\n" +
                "}";

        Response response = given()
                .baseUri(BASEURL)
                .basePath(loginPath)
                .header("Content-Type ","application/json")
                .body(userLoginPayload)
                .log().all()
                .post()
                .then().extract().response();

        userToken = response.jsonPath().getString("data.token");
        System.out.println("User Token"+ userToken);


    }
}
