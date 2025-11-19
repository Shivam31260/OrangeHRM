package com.context;

import com.base.DriverManager;
import com.pages.LoginPage;
 
public class TestContext {
 
    public static LoginPage login;
 
    public static void initPages() {
        DriverManager.getDriver();
        login = new LoginPage(null);
    }
}