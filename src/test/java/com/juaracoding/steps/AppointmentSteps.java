package com.juaracoding.steps;

import com.juaracoding.utils.DriverManager;
import io.cucumber.java.en.*;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;   



public class AppointmentSteps {

    WebDriver driver = DriverManager.getDriver();

    @Given("user is on CURA login page")
    public void user_is_on_cura_login_page() {
        driver.get("https://katalon-demo-cura.herokuapp.com/");
        driver.findElement(By.id("btn-make-appointment")).click();
    }

    @When("user logs in with valid username and password")
    public void user_logs_in_with_valid_username_and_password() {
        driver.findElement(By.id("txt-username")).sendKeys("John Doe");
        driver.findElement(By.id("txt-password")).sendKeys("ThisIsNotAPassword");
        driver.findElement(By.id("btn-login")).click();
    }

    @When("user books an appointment")
    public void user_books_an_appointment() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    // Facility
    WebElement facility = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("combo_facility"))
    );
    new Select(facility).selectByVisibleText("Tokyo CURA Healthcare Center");

    // Apply hospital readmission
    driver.findElement(By.id("chk_hospotal_readmission")).click();

    // Healthcare program
    driver.findElement(By.id("radio_program_medicare")).click();

    // ====== VISIT DATE (INI KUNCI UTAMA) ======
    WebElement visitDate = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("txt_visit_date"))
    );

    WebElement visitDateInput = wait.until(
        ExpectedConditions.elementToBeClickable(By.id("txt_visit_date"))
    );
    visitDateInput.click();
    WebElement date = wait.until(
        ExpectedConditions.elementToBeClickable(
                By.xpath("//td[@class='day' and text()='15']")
        )
    );
    date.click();
    visitDate.sendKeys(Keys.TAB); // trigger JS

    // Comment
    driver.findElement(By.id("txt_comment")).sendKeys("Booking via automation");

    // Submit
    driver.findElement(By.id("btn-book-appointment")).click();
    }


    @Then("appointment should be booked successfully")
    public void appointment_should_be_booked_successfully() {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    // TUNGGU sampai judul berubah
    wait.until(ExpectedConditions.visibilityOfElementLocated(
        By.xpath("//h2[text()='Appointment Confirmation']")
    ));

    String confirmationText = driver
        .findElement(By.xpath("//h2"))
        .getText();

        Assert.assertEquals(confirmationText, "Appointment Confirmation");

    }


}
