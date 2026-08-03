package requestBuilder;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static commons.Paths.BASEURL;
import static io.restassured.RestAssured.given;

public class AdminRequestBuilder {
    static public String adminUsername = "admin@gmail.com";
    static public String adminPassword = "@12345678";
    static public String adminToken;


    public static Response adminLogin() {



        Response response = UserRequestBuilder.userLogin(adminUsername, adminPassword);
        adminToken = response.jsonPath().getString("data.token");
        return response;
    }

    public static Response approveUser() {
       /* String apiPath = "/APIDEV/admin/users/{userId}/approve";

        return given()
                .baseUri(BASE_URL)
                .basePath(apiPath)
                .pathParams("userId", UserRequestBuilder.registeredUserId)
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + adminToken)
                .log().all()
            .when()
                .put()
            .then()
                .extract().response();
        */
        String apiPath = "/APIDEV/admin/users/" + UserRequestBuilder.registeredUserId + "/approve";
        return given()
                .baseUri(BASEURL)
                .basePath(apiPath)
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + adminToken)
                .log().all()
                .when()
                .put()
                .then()
                .extract().response();

    }

}
