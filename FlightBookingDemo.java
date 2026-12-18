
package demo.flight_booking_selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.annotations.AfterClass;

public class FlightBookingDemo {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setUp() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://blazedemo.com/");

        System.out.println("Flight Booking Website Opened!");
    }

    @Test(priority = 1)
    public void searchFlight() {

        Select fromCity = new Select(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.name("fromPort"))));

        fromCity.selectByVisibleText("Boston");

        Select toCity = new Select(
                driver.findElement(By.name("toPort")));

        toCity.selectByVisibleText("London");

        driver.findElement(By.cssSelector("input[type='submit']")).click();

        System.out.println("Flight Search Completed!");
    }

    @Test(priority = 2, dependsOnMethods = "searchFlight")
    public void selectFlight() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("table input[type='submit']"))).click();

        System.out.println("Flight Selected Successfully!");
    }

    @Test(priority = 3, dependsOnMethods = "selectFlight")
    public void enterPassengerDetails() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("inputName"))).sendKeys("Riya Sharma");

        driver.findElement(By.id("address")).sendKeys("101 MG Road");
        driver.findElement(By.id("city")).sendKeys("Panaji");
        driver.findElement(By.id("state")).sendKeys("Goa");
        driver.findElement(By.id("zipCode")).sendKeys("403001");

        Select cardType = new Select(
                driver.findElement(By.id("cardType")));

        cardType.selectByVisibleText("Visa");

        driver.findElement(By.id("creditCardNumber"))
                .sendKeys("4111222233334444");

        driver.findElement(By.id("creditCardMonth")).clear();
        driver.findElement(By.id("creditCardMonth")).sendKeys("12");

        driver.findElement(By.id("creditCardYear")).clear();
        driver.findElement(By.id("creditCardYear")).sendKeys("2028");

        driver.findElement(By.id("nameOnCard"))
                .sendKeys("Riya Sharma");

        System.out.println("Passenger Details Entered!");
    }

    @Test(priority = 4, dependsOnMethods = "enterPassengerDetails")
    public void confirmBooking() {

        driver.findElement(By.cssSelector("input[type='submit']")).click();

        String heading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("h1"))).getText();

        System.out.println("Confirmation Heading: " + heading);

        Assert.assertEquals(
                heading.trim(),
                "Thank you for your purchase today!",
                "Flight booking confirmation failed!");

        System.out.println("TEST PASSED: Flight Booking Completed!");
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }

        System.out.println("Browser Closed!");
    }
}
