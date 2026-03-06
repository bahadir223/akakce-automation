package com.akakce.steps;

import com.akakce.utils.BookingPayloads;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.Assert;

import static io.restassured.RestAssured.given;

public class BookingSteps {

    private static final String BASE_URL = "https://restful-booker.herokuapp.com";
    private static String token;
    private static int bookingId;
    private Response response;

    @Given("user creates a token with valid credentials")
    public void userCreatesToken() {
        RestAssured.baseURI = BASE_URL;
        response = given()
                .header("Content-Type", "application/json")
                .body(BookingPayloads.authPayload())
                .post("/auth");

        Assert.assertEquals(200, response.getStatusCode());
        token = response.jsonPath().getString("token");
        Assert.assertNotNull("Token is null!", token);
        System.out.println("Token: " + token);
    }

    @Given("user gets all bookings")
    public void userGetsAllBookings() {
        response = given()
                .header("Content-Type", "application/json")
                .get(BASE_URL + "/booking");

        Assert.assertEquals(200, response.getStatusCode());
        System.out.println("Booking list: " + response.getBody().asString());
    }

    @Given("user creates a new booking")
    public void userCreatesNewBooking() {
        response = given()
                .header("Content-Type", "application/json")
                .body(BookingPayloads.createBookingPayload())
                .post(BASE_URL + "/booking");

        Assert.assertEquals(200, response.getStatusCode());
        bookingId = response.jsonPath().getInt("bookingid");
        System.out.println("Created Booking ID: " + bookingId);
    }

    @Then("booking id should be returned")
    public void bookingIdShouldBeReturned() {
        Assert.assertTrue("Booking ID 0 or negative!", bookingId > 0);
    }

    @Given("user gets booking by id")
    public void userGetsBookingById() {
        response = given()
                .header("Content-Type", "application/json")
                .get(BASE_URL + "/booking/" + bookingId);

        Assert.assertEquals(200, response.getStatusCode());
    }

    @Then("booking details should be returned")
    public void bookingDetailsShouldBeReturned() {
        String firstname = response.jsonPath().getString("firstname");
        Assert.assertEquals("Bahadir", firstname);
    }

    @Given("user updates the booking")
    public void userUpdatesBooking() {
        response = given()
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("Cookie", "token=" + token)
                .body(BookingPayloads.updateBookingPayload())
                .put(BASE_URL + "/booking/" + bookingId);

        Assert.assertEquals(200, response.getStatusCode());
    }

    @Then("booking should be updated successfully")
    public void bookingShouldBeUpdated() {
        String firstname = response.jsonPath().getString("firstname");
        Assert.assertEquals("Leo", firstname);
    }

    @Given("user partially updates the booking")
    public void userPartiallyUpdatesBooking() {
        response = given()
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("Cookie", "token=" + token)
                .body(BookingPayloads.partialUpdatePayload())
                .patch(BASE_URL + "/booking/" + bookingId);

        Assert.assertEquals(200, response.getStatusCode());
    }

    @Then("booking should be partially updated successfully")
    public void bookingShouldBePartiallyUpdated() {
        String firstname = response.jsonPath().getString("firstname");
        Assert.assertEquals("UpdatedName", firstname);
    }

    @Given("user deletes the booking")
    public void userDeletesBooking() {
        response = given()
                .header("Content-Type", "application/json")
                .header("Cookie", "token=" + token)
                .delete(BASE_URL + "/booking/" + bookingId);

        Assert.assertEquals(201, response.getStatusCode());
    }

    @Then("booking should be deleted successfully")
    public void bookingShouldBeDeleted() {
        response = given()
                .get(BASE_URL + "/booking/" + bookingId);
        Assert.assertEquals(404, response.getStatusCode());
    }
}