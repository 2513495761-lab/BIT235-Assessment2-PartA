package com.example.wikiapp.service;

import com.example.wikiapp.model.LoginForm;
import com.example.wikiapp.repository.CredentialRepository;
import org.springframework.stereotype.Service;

/*
 * Name: Lu Chenjingqi
 * Student ID: 4228122126
 * Assessment 2 - Part A: Wiki Administrator Login
 *
 * AuthService is the SERVICE layer of this application.
 * It contains the business rule "are these credentials correct?".
 * The Controller only asks this class for a yes/no answer, so the login rule
 * lives in one place and is easy to change later (for example when a real
 * database is added in Part B).
 */
@Service
public class AuthService {

    /** The repository that supplies the accepted username and password. */
    private final CredentialRepository credentialRepository;

    /**
     * Constructor injection: Spring passes in the CredentialRepository
     * automatically when it creates this service.
     *
     * @param credentialRepository the repository with the hard coded credentials
     */
    public AuthService(CredentialRepository credentialRepository) {
        this.credentialRepository = credentialRepository;
    }

    /**
     * Checks the submitted credentials against the accepted ones.
     *
     * @param loginForm the username and password typed by the user
     * @return true only when both the username and the password match
     */
    public boolean authenticate(LoginForm loginForm) {

        // Guard clause: no form at all means the login cannot be valid.
        if (loginForm == null) {
            return false;
        }

        // Read the two values out of the form object.
        String username = loginForm.getUsername();
        String password = loginForm.getPassword();

        // Guard clause: an empty field can never match the stored values.
        if (username == null || password == null) {
            return false;
        }

        /*
         * Compare with equals() (content) rather than == (object reference).
         * Both the username AND the password must match, so the two checks are
         * joined with && (logical AND).
         */
        boolean usernameMatches = username.equals(credentialRepository.getAcceptedUsername());
        boolean passwordMatches = password.equals(credentialRepository.getAcceptedPassword());

        return usernameMatches && passwordMatches;
    }
}
