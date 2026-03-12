package com.jobportal.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegisterAndPostJobTest {

    private WebDriver driver;
    private WebDriverWait wait;
    private final String BASE_URL = "http://localhost:3000";

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void testFullEmployerFlow() {
        // 1. Register as Employer
        driver.get(BASE_URL + "/register");
        
        String email = "employer_" + System.currentTimeMillis() + "@test.com";
        
        driver.findElement(By.name("name")).sendKeys("Test Employer");
        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("password")).sendKeys("password123");
        
        Select roleSelect = new Select(driver.findElement(By.name("role")));
        roleSelect.selectByValue("employer");
        
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        
        // Wait for SweetAlert success
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("swal2-success")));
        driver.findElement(By.className("swal2-confirm")).click();

        // 2. Login
        driver.get(BASE_URL + "/login");
        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("password")).sendKeys("password123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        
        // Wait for login success
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("swal2-success")));
        driver.findElement(By.className("swal2-confirm")).click();

        // 3. Post a Job
        driver.get(BASE_URL + "/post-job");
        
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("title")));
        driver.findElement(By.name("title")).sendKeys("Software Engineer");
        driver.findElement(By.name("company")).sendKeys("Tech Corp");
        driver.findElement(By.name("location")).sendKeys("Bangalore");
        driver.findElement(By.name("salary")).sendKeys("1500000");
        driver.findElement(By.name("experience")).sendKeys("3 years");
        driver.findElement(By.name("skills")).sendKeys("Java, Spring Boot, React");
        
        Select typeSelect = new Select(driver.findElement(By.name("jobType")));
        typeSelect.selectByVisibleText("Full-time");
        
        driver.findElement(By.name("description")).sendKeys("We are looking for a skilled Software Engineer.");
        
        // Click Post Job button
        driver.findElement(By.xpath("//button[contains(text(), 'Post Job')]")).click();

        // Verify Job Posted success message
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("swal2-success")));
        WebElement successPopup = driver.findElement(By.className("swal2-title"));
        assertTrue(successPopup.getText().contains("Job Posted"));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
