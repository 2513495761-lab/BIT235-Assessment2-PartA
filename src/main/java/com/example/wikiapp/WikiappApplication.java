package com.example.wikiapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
 * Name: Lu Chen Jingqi
 * Student ID: S1580905
 * Assessment 2 - Part A: Wiki Administrator Login
 *
 * WikiappApplication is the entry point of the Spring Boot application.
 * @SpringBootApplication turns on auto-configuration and component scanning,
 * so every class in this package and below it is discovered by Spring.
 */
@SpringBootApplication
public class WikiappApplication {

	public static void main(String[] args) {
		SpringApplication.run(WikiappApplication.class, args);
	}

}
