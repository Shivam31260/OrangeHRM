package com.pages;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.WebElement;

import com.base.*;

public class LoginPage extends BasePage{


    // Locators
    @FindBy(name="username")
    private WebElement usernameField;
    
    @FindBy(name="password")
    private WebElement passwordField;
    
    @FindBy(xpath="//button[@type='submit']")
    private WebElement loginButton;
    
    @FindBy(xpath="//p[contains(@class,'oxd-alert-content-text')]")
    private WebElement errorMessage;

    // Constructor

    // Actions
    public void enterUsername(String username) {
//        driver.findElement(usernameField).sendKeys(username);
        type(usernameField, username); 
    }

    public void enterPassword(String password) {
        type(passwordField, password); 
    }

    public void clickLogin() {
        click(loginButton); 
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }
}