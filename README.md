# Selenium Test Automation Framework (Java + TestNG)

## Overview
This project demonstrates a scalable Selenium automation framework developed using Java, TestNG, Maven, and the Page Object Model (POM) design pattern. The framework is designed to support functional UI automation for web applications with clean architecture and reusability.

## Tech Stack
- Java (JDK 21)
- Selenium WebDriver 4
- TestNG
- Maven
- WebDriverManager

## Framework Design
- Page Object Model (POM)
- TestNG lifecycle annotations
- Explicit waits for synchronization
- Config-driven execution using properties file
- Reusable base test setup

## Project Structure
selenium-testng-framework
├── pom.xml
├── README.md
├── src
│ ├── main
│ │ └── java
│ │ ├── pages
│ │ └── utils
│ └── test
│ └── java
│ ├── base
│ └── tests
│ └── resources
│ └── config.properties


## Application Under Test
https://the-internet.herokuapp.com/login

## Test Coverage
- Valid login scenario
- Invalid login scenario
- Assertion of success and error messages

## How to Run Tests
1. Clone the repository
2. Navigate to the project root
3. Run the following command:
    mvn clean test


## Key Highlights
- Centralized WebDriver management
- No hardcoded URLs (environment driven)
- Explicit waits instead of Thread.sleep
- Easily extendable for cross-browser and reporting support

## Author
Dipanshi Panwar  
QA Engineer | Manual & Automation Testing
