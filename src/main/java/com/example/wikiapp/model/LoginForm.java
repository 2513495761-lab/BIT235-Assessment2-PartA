package com.example.wikiapp.model;

/*
 * Name: Lu Chenjingqi
 * Student ID: 4228122126
 * Assessment 2 - Part A: Wiki Administrator Login
 *
 * LoginForm is the MODEL of this application.
 * It is a simple Java object (a "bean") that holds the data the user types
 * into the login form. Spring automatically fills it from the HTTP request.
 */
public class LoginForm {

    /** The username typed into the form. */
    private String username;

    /** The password typed into the form. */
    private String password;

    /**
     * Default constructor.
     * Spring needs it so it can create an empty LoginForm before binding
     * the form data onto it.
     */
    public LoginForm() {
    }

    /**
     * Convenience constructor used in tests.
     *
     * @param username the username to store
     * @param password the password to store
     */
    public LoginForm(String username, String password) {
        this.username = username;
        this.password = password;
    }

    /** Returns the username that was submitted. */
    public String getUsername() {
        return username;
    }

    /** Stores the username submitted by the form. */
    public void setUsername(String username) {
        this.username = username;
    }

    /** Returns the password that was submitted. */
    public String getPassword() {
        return password;
    }

    /** Stores the password submitted by the form. */
    public void setPassword(String password) {
        this.password = password;
    }
}
