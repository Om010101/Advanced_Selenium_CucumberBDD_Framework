package com.om.framework.pages;

import com.om.framework.utils.Log;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class BookMyShowPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(id = "city")
    private WebElement citySelector;

    @FindBy(xpath = "//input[@placeholder='Search for Movies, Events, Plays, Sports and Activities']")
    private WebElement searchBox;

    @FindBy(xpath = "//div[contains(@class,'movie-card')]")
    private List<WebElement> movieResults;

    @FindBy(xpath = "//button[contains(text(),'Book tickets')]")
    private WebElement bookTicketsButton;

    @FindBy(xpath = "//div[contains(@class,'showtime-pill')]")
    private List<WebElement> showTimings;

    @FindBy(xpath = "//div[contains(@class,'seat-selector')]//input")
    private WebElement numberOfSeatsInput;

    @FindBy(xpath = "//button[contains(text(),'Select Seats')]")
    private WebElement selectSeatsButton;

    @FindBy(xpath = "//div[contains(@class,'available-seat')]")
    private List<WebElement> availableSeats;

    @FindBy(xpath = "//button[contains(text(),'Pay')]")
    private WebElement payButton;

    @FindBy(xpath = "//div[contains(@class,'booking-summary')]")
    private WebElement bookingSummary;

    public BookMyShowPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void navigateToHomePage() {
        Log.info("Navigating to BookMyShow homepage");
        driver.get("https://in.bookmyshow.com");
    }

    public void selectCity(String city) {
        Log.info("Selecting city: " + city);
        wait.until(ExpectedConditions.elementToBeClickable(citySelector));
        citySelector.click();
        driver.findElement(By.xpath("//div[text()='" + city + "']")).click();
    }

    public void searchMovie(String movieName) {
        Log.info("Searching for movie: " + movieName);
        wait.until(ExpectedConditions.elementToBeClickable(searchBox));
        searchBox.sendKeys(movieName);
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
            By.xpath("//div[contains(@class,'movie-card')]"), 0));
    }

    public void selectFirstShow() {
        Log.info("Selecting first available show");
        wait.until(ExpectedConditions.elementToBeClickable(movieResults.get(0)));
        movieResults.get(0).click();
        wait.until(ExpectedConditions.elementToBeClickable(bookTicketsButton));
        bookTicketsButton.click();
        wait.until(ExpectedConditions.elementToBeClickable(showTimings.get(0)));
        showTimings.get(0).click();
    }

    public void selectNumberOfSeats(String numberOfSeats) {
        Log.info("Selecting " + numberOfSeats + " seats");
        wait.until(ExpectedConditions.elementToBeClickable(numberOfSeatsInput));
        numberOfSeatsInput.clear();
        numberOfSeatsInput.sendKeys(numberOfSeats);
        selectSeatsButton.click();
    }

    public void selectAvailableSeats() {
        Log.info("Selecting available seats");
        wait.until(ExpectedConditions.elementToBeClickable(availableSeats.get(0)));
        // Select seats based on the number of seats required
        int seatsToSelect = Integer.parseInt(numberOfSeatsInput.getAttribute("value"));
        for (int i = 0; i < seatsToSelect && i < availableSeats.size(); i++) {
            availableSeats.get(i).click();
        }
    }

    public void proceedToPayment() {
        Log.info("Proceeding to payment");
        wait.until(ExpectedConditions.elementToBeClickable(payButton));
        payButton.click();
    }

    public boolean isBookingSummaryDisplayed() {
        Log.info("Verifying booking summary");
        return wait.until(ExpectedConditions.visibilityOf(bookingSummary)).isDisplayed();
    }
}