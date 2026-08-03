package userTests;

import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import payloadBuilder.UserPayload;
import requestBuilder.AdminRequestBuilder;
import requestBuilder.UserRequestBuilder;
import utils.DatabaseConnection;

import java.sql.SQLException;

import static commons.Paths.BASEURL;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class UserRegistractionTest {
    static String firstName;
    static String lastName;
    static String userEmail;
    static String password;
    static String groupId;

    static Faker faker = new Faker();

    @BeforeClass
    public static void setupDate() throws SQLException {

        firstName = faker.name().firstName();
        lastName = faker.name().lastName();
        userEmail = "Group3" + faker.internet().emailAddress(); //unique email for each test run
        password = "7654321!";
        groupId = "0d4364c2-3476-44dc-abfb-cc901b254ef2";

        DatabaseConnection.dbConnection("Group3jacquelyne.stroman@hotmail.com");

//        firstName = "John";
//        lastName = "Doe";
//        userEmail = "johndoe" + System.currentTimeMillis() + "@example.com"; //unique email for each test run
//        password = "Password123!";
//        groupId = "0d4364c2-3476-44dc-abfb-cc901b254ef2";


    }

    @Test (priority = 1)
    public void userRegistrationTest() {
        Response response = UserRequestBuilder.userRegistration(firstName, lastName, userEmail, password, groupId);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 201);

//       Assert.assertEquals(response.getStatusCode(), 201);
//        String actualFirstName = response.jsonPath().getString("data.firstName");
//        Assert.assertEquals(actualFirstName,firstName);
//        System.out.println("Expected : John"+ "Actual: "+firstName);

    }

    @Test (priority = 2)
    public void testAdminLogin() {
        Response response = AdminRequestBuilder.adminLogin();
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test (priority = 3)
    public void testUserApproval() {
        AdminRequestBuilder.approveUser()
                .then()
                .log().all()
                .assertThat()
                .body("success", equalTo(true));

    }
    @Test (priority = 4)
    public void testUserLoginAfterApproval() {
        //User logins not saved on Database.
       /* UserRequestBuilder.userLogin(userEmail, password)
                .then()
                .log().all()
                .assertThat()
                .body("message", equalTo("Login successful"));*/

        //User logins saved on Database.
        UserRequestBuilder.userLogin(DatabaseConnection.getEmailAddress, DatabaseConnection.getPassword)
                .then()
                .log().all()
                .assertThat()
                .body("message", equalTo("Login successful"));

       // Do invalid users
    }

}
