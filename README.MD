# **Gowit QA Automation Case Study**

This repository contains the test automation solution for the Gowit QA Case Study. The project implements a scalable framework covering both UI Automation (using Page Object Model) and API Automation (using Service Object Model with Mock Data).

## **🛠 Tech Stack**

The framework is built using the following technologies:

**Language:** Java 17

**Automation Tool:** Playwright (Java) v1.40.0

**Test Runner:** JUnit 5 (Jupiter)

**Build Tool:** Maven

**JSON Processing:** Gson

## **## 📂 Project Structure**

The project follows industry-standard design patterns to ensure modularity and maintainability:

```text
src
├── main
│   ├── java
│   │   ├── api            # API Service classes (Service Object Model)
│   │   ├── models         # POJO classes for JSON Serialization
│   │   └── pages          # Page classes (Page Object Model)
│   │       └── locators   # Static locator constants
└── test
    ├── java
        ├── apitests       # API Test scenarios (Mocked)
        ├── uitests        # UI Test scenarios (DemoBlaze)
        └── base           # Base Test classes for setup/teardown
```       

## **🚀 Prerequisites**

Ensure you have the following installed on your machine:

**Java JDK 17** or higher

**Maven**

## **⚙️ Installation**

Clone the repository:

```text
Bash

git clone <repository_url>
```
Navigate to the project directory:

```text
Bash

cd Gowit-Automation-CaseStudy
```
Install dependencies:

```text
Bash

mvn clean install
```
(Playwright browsers will be downloaded automatically during the first build).

## **🏃‍♂️ Execution Instructions**

You can execute the tests via the command line or using an IDE (IntelliJ IDEA recommended).

**1. Run All Tests**
   To execute both UI and API test suites:

```text
Bash

mvn test
```
**2. Run Only UI Tests**
   Executes the Selenium/Playwright scenarios on demoblaze.com.

```text
Bash

mvn -Dtest=DemoBlazeTests test
```
**Note:** UI tests run in Headless: false mode by default (visible browser) as configured in BaseUITest.java.

**3. Run Only API Tests**
   Executes the backend scenarios using Mock Data.

```text
Bash

mvn -Dtest=*ApiTests test
```

## **✅ Test Coverage**

### **🔌 API Tests (Mocked)**

Per the case study requirements, all API tests run against a mocked environment (no real backend connection).

Auth: Login scenarios (Positive Token / Negative 401).

Create Order: Valid creation (201) and validations for missing fields/invalid quantity (400).

Get Order: Retrieve order details (200) and handling non-existent orders (404).

Update Order: Full update via PUT (Positive 200 / Negative 400) and Partial status update via PATCH (Positive 200 / Negative 400).

### **🖥️ UI Tests**

Automated scenarios on https://demoblaze.com/:

**Category & Product Detail:** Verifies category navigation ("Laptops"), product selection, and details (Name, Price, Button).

**Add to Cart:** Validates adding a product to the cart, handling browser alerts, and verifying cart contents.

**Submission:** Completed according to the QA Case Study requirements.