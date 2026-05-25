/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.accountcreation;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author PC
 */
public class AccountCreationTest {
    
    public AccountCreationTest() {
    }
    @org.junit.jupiter.api.BeforeAll
    public static void setUpClass() throws Exception {
    }

    @org.junit.jupiter.api.AfterAll
    public static void tearDownClass() throws Exception {
    }

    @org.junit.jupiter.api.BeforeEach
    public void setUp() throws Exception {
    }

    @org.junit.jupiter.api.AfterEach
    public void tearDown() throws Exception {
    }

    
    @BeforeAll
   public static void setUpClass() {
       System.out.println("Setup class");
    }
    
    @AfterAll
   public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
        System.out.println("Setup before each s");
    }
    
    @AfterEach
   public void tearDown() {
    }  }

    @BeforeAll
    public static void setUpClass() throws Exception {
    }

    @AfterAll
    public static void tearDownClass() throws Exception {
    }

    @BeforeEach
    public void setUp() throws Exception {
    }

    @AfterEach
    public void tearDown() throws Exception {
    }

    /**
     * Test of main method, of class AccountCreation.
     */
    @org.junit.jupiter.api.Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        AccountCreation.main(args);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of usernameValidation method, of class AccountCreation.
     */
    @org.junit.jupiter.api.Test
    public void testUsernameValidation() {
        System.out.println("usernameValidation");
        String username = "";
        AccountCreation.usernameValidation(username);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of passwordValidation method, of class AccountCreation.
     */
    @org.junit.jupiter.api.Test
    public void testPasswordValidation() {
        System.out.println("passwordValidation");
        String password = "";
        boolean expResult = false;
        boolean result = AccountCreation.passwordValidation(password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of validCellphone method, of class AccountCreation.
     */
    @org.junit.jupiter.api.Test
    public void testValidCellphone() {
        System.out.println("validCellphone");
        String phoneNumber = "";
        boolean expResult = false;
        boolean result = AccountCreation.validCellphone(phoneNumber);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");

    
}
