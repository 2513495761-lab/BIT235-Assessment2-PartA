package com.example.wikiapp.controller;

import com.example.wikiapp.model.LoginForm;
import com.example.wikiapp.service.AuthService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

/*
 * Name: Lu Chenjingqi
 * Student ID: 4228122126
 * Assessment 2 - Part A: Wiki Administrator Login
 *
 * LoginController is the CONTROLLER layer of this application.
 * It receives the browser requests, calls the service, and chooses which
 * Thymeleaf page (the VIEW) is shown back to the user:
 *
 *   GET  /       -> login.html   (the login screen)
 *   POST /login  -> welcome.html (correct credentials)
 *                -> error.html   (wrong or missing credentials)
 */
@Controller
public class LoginController {

    /** The service that performs the login check. */
    private final AuthService authService;

    /**
     * Constructor injection: Spring passes in the AuthService.
     *
     * @param authService the service used to validate the credentials
     */
    public LoginController(AuthService authService) {
        this.authService = authService;
    }

    /**
     * Handles GET / - the first page the browser asks for.
     * An empty LoginForm is put in the Model so the Thymeleaf form has an
     * object to bind its fields to.
     *
     * @param model the Model that carries data to the view
     * @return the name of the login template
     */
    @GetMapping("/")
    public String showLoginPage(Model model) {

        // Hand an empty form to the page so th:object has something to use.
        model.addAttribute("loginForm", new LoginForm());

        // Thymeleaf resolves "login" to templates/login.html.
        return "login";
    }

    /**
     * Handles the form submission (POST /login).
     * @ModelAttribute binds the submitted username and password onto a new
     * LoginForm object automatically.
     *
     * @param loginForm the form data sent by the browser
     * @param model     the Model that carries data to the view
     * @return "welcome" when the details are correct, otherwise "error"
     */
    @PostMapping("/login")
    public String handleLogin(@ModelAttribute LoginForm loginForm, Model model) {

        // Ask the service layer whether these credentials are acceptable.
        boolean valid = authService.authenticate(loginForm);

        if (valid) {
            // Success: send the username to the welcome page so it can greet the user.
            model.addAttribute("username", loginForm.getUsername());
            return "welcome";
        }

        // Failure: put a friendly message in the Model and show the error page.
        model.addAttribute("errorMessage",
                "Invalid username or password. Please check your details and try again.");
        return "error";
    }
}
