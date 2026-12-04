# Gin & Juice Automation Testing Suite

Automated UI test suite for the **Gin & Juice** web application, built using **Java**, **Selenium WebDriver**, **TestNG**, and **Maven**, following the **Page Object Model (POM)** design pattern.

## Tech Stack
- **Language:** Java
- **Automation Framework:** Selenium WebDriver
- **Test Runner:** TestNG
- **Build Tool:** Maven (`pom.xml`)
- **Design Pattern:** Page Object Model (POM)
- **Version Control:** Git & GitHub

## Test Coverage
- Top and footer navigation validation
- Product catalog, product detail, and search workflows
- Blog and story page checks
- Cart and account/login flows

## Prerequisites
- **Java JDK** installed and configured
- **Apache Maven** installed (or dependencies resolved via IDE)
- **Git** installed

## How to Run Tests

### Using TestNG XML
Open `testng.xml` in Eclipse and run via **Run As > TestNG Suite**.

### Using Command Prompt (Maven)
Open Command Prompt in the project root folder and run:
```bash
mvn test