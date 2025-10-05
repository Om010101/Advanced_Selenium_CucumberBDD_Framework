package com.om.framework.stepdefs;

import com.om.framework.base.BaseClass;
import com.om.framework.pages.BookMyShowPage;
import com.om.framework.utils.Log;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class BookMyShowStepDefs extends BaseClass {
    private BookMyShowPage bookMyShowPage;

    @Given("user is on BookMyShow homepage")
    public void userIsOnBookMyShowHomepage() {
        Log.info("Opening BookMyShow homepage");
        bookMyShowPage = new BookMyShowPage(driver);
        bookMyShowPage.navigateToHomePage();
    }

    @When("user selects {string} as city")
    public void userSelectsCity(String city) {
        Log.info("Selecting city: " + city);
        bookMyShowPage.selectCity(city);
    }

    @When("user searches for movie {string}")
    public void userSearchesForMovie(String movieName) {
        Log.info("Searching for movie: " + movieName);
        bookMyShowPage.searchMovie(movieName);
    }

    @When("user selects the first available show")
    public void userSelectsFirstAvailableShow() {
        Log.info("Selecting first available show");
        bookMyShowPage.selectFirstShow();
    }

    @When("user selects {string} seats")
    public void userSelectsSeats(String numberOfSeats) {
        Log.info("Selecting " + numberOfSeats + " seats");
        bookMyShowPage.selectNumberOfSeats(numberOfSeats);
    }

    @When("user selects available seats")
    public void userSelectsAvailableSeats() {
        Log.info("Selecting available seats");
        bookMyShowPage.selectAvailableSeats();
    }

    @When("user proceeds to payment")
    public void userProceedsToPayment() {
        Log.info("Proceeding to payment");
        bookMyShowPage.proceedToPayment();
    }

    @Then("booking summary should be displayed correctly")
    public void bookingSummaryShouldBeDisplayedCorrectly() {
        Log.info("Verifying booking summary");
        Assert.assertTrue(bookMyShowPage.isBookingSummaryDisplayed(), 
            "Booking summary is not displayed");
    }
}