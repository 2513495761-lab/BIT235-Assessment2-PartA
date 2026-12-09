package com.example.wikiapp.repository;

import org.springframework.stereotype.Repository;

/*
 * Name: Lu Chenjingqi
 * Student ID: 4228122126
 * Assessment 2 - Part A: Wiki Administrator Login
 *
 * CredentialRepository is the REPOSITORY layer of this application.
 * In a real system this class would read the username and password from a
 * database. For Part A no database is used, so the accepted credentials are
 * hard coded here and the rest of the application asks this class for them.
 * Keeping them here means the Controller and Service never "know" the values -
 * they only ask the repository.
 */
@Repository
public class CredentialRepository {

    /*
     * The only username and password that are accepted.
     * The task says: first name in lower case + "123".
     */
    private static final String ACCEPTED_USERNAME = "chenjingqi";
    private static final String ACCEPTED_PASSWORD = "123";

    /**
     * Returns the one username the application accepts.
     */
    public String getAcceptedUsername() {
        return ACCEPTED_USERNAME;
    }

    /**
     * Returns the one password the application accepts.
     */
    public String getAcceptedPassword() {
        return ACCEPTED_PASSWORD;
    }
}
