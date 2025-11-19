package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AdminPage {

    private WebDriver driver;

    // Locators
    private By adminMenu = By.xpath("//*[contains(@class, 'oxd-main-menu-item')]");
    private By usernameField = By.xpath("//label[text()='Username']/following::input[1]");
    private By roleDropdown = By.xpath("//label[text()='User Role']/following::div[contains(@class, 'oxd-select-text')]");
    private By statusDropdown = By.xpath("//label[text()='Status']/following::div[contains(@class, 'oxd-select-text')]");
    private By employeeNameField = By.xpath("//label[text()='Employee Name']/following::input[1]");
    private By firstSuggestion = By.xpath("//div[@role='listbox']//div[contains(@class, 'oxd-autocomplete-option')]");
    private By searchButton = By.xpath("//*[contains(@class, 'oxd-button--secondary')]");
    private By resultCard = By.xpath("//div[contains(@class, 'oxd-table-card')]");

    // Constructor
    public AdminPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void navigateToAdminModule() {
        driver.findElement(adminMenu).click();
    }

    public void enterUsername(String username) {
        WebElement field = driver.findElement(usernameField);
        field.click();
        field.sendKeys(username);
    }

    public void selectUserRole(String role) {
        driver.findElement(roleDropdown).click();
        driver.findElement(By.xpath("//div[@role='listbox']//span[text()='" + role + "']")).click();
    }

    public void enterEmployeeName(String name) throws InterruptedException {
        WebElement field = driver.findElement(employeeNameField);
        field.click();
        field.sendKeys(name);
        Thread.sleep(2000); // Optional: replace with WebDriverWait
        driver.findElement(firstSuggestion).click();
    }

    public void selectStatus(String status) {
        driver.findElement(statusDropdown).click();
        driver.findElement(By.xpath("//div[@role='listbox']//span[text()='" + status + "']")).click();
    }

    public void clickSearch() {
        driver.findElement(searchButton).click();
    }

    public boolean isResultDisplayed() {
        return driver.findElement(resultCard).isDisplayed();
    }
}