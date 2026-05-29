package StepDefinations;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import pojos.LoginPOJO;

public class LoginSteps {
    private RequestSpecification request;
    public Response response;
    private static String token; // Static so other step definition classes can reuse this token later!

    @Given("The Auth API base URIs is configured")
    public void the_auth_api_base_uris_is_configured() {
        RestAssured.baseURI = "https://dummyjson.com";
        request = RestAssured.given()
                .contentType(ContentType.JSON)
                .log().all();
    }

    @When("I send a POST request to {string} with username {string} and password {string}")
    public void i_send_a_post_request_to_with_username_and_password(String endpoint, String username, String password) {
        // Create the payload using the POJO
        LoginPOJO loginPayload = new LoginPOJO(username, password, 30);

        // Send the POST request passing the object into .body()
        response = request.body(loginPayload).when().post(endpoint);
    }
    @Then("The response status code should be {int}")
    public void the_response_status_code_should_be(Integer statusCode) {
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), (int) statusCode);
    }
    @Then("The response should contain a valid {string}")
    public void the_response_should_contain_a_valid(String key) {
        response.then().log().all();

        // Extract the token from the JSON response body
        token = response.jsonPath().getString(key);

        // Verify that the token is not null or empty
        Assert.assertNotNull(token, "Token generation failed!");
        Assert.assertFalse(token.isEmpty(), "Generated token is empty!");

        System.out.println("Extracted Authentication Token: " + token);
    }
}
