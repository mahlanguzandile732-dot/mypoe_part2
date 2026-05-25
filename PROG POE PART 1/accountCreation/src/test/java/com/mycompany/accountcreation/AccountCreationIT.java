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
public class AccountCreationIT {
    
    public AccountCreationIT() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of main method, of class AccountCreation.
     */
    @Test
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
    @Test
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
    @Test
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
    @Test
    public void testValidCellphone() {
        System.out.println("validCellphone");
        String phoneNumber = "";
        boolean expResult = false;
        boolean result = AccountCreation.validCellphone(phoneNumber);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
