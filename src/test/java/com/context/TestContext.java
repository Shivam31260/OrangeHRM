package com.context;

import com.base.DriverManager;
import com.pages.*;
 
public class TestContext {
 
    public static LoginPage login;
    public static AdminPage admin;
    public static PIMPage PIM;
    public static LeavePage leave;
    
    public static void initPages() {
        DriverManager.getDriver();
        login = new LoginPage();
        admin=new AdminPage();
        PIM=new PIMPage();
        leave=new LeavePage();
    }
}