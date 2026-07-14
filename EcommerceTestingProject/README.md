# Ecommerce Application Testing Project

**Author:** Omkar
**Type:** Personal practice project for QA/Test Engineer job applications
**Application Under Test:** [https://automationexercise.com](https://automationexercise.com) — a public demo eCommerce site built specifically for practicing manual, automation, and API testing.

## Project Objective
To demonstrate practical, hands-on testing skills across the full testing lifecycle of an eCommerce web application:
- Manual Testing (test case design)
- Automation Testing (Selenium + TestNG, Java, Page Object Model)
- API Testing (Postman)
- Database/Backend Testing (SQL)

## Folder Structure
```
EcommerceTestingProject/
├── pom.xml                          -> Maven project file (dependencies: Selenium, TestNG, WebDriverManager)
├── testng.xml                       -> TestNG suite file that runs all test cases
├── src/
│   ├── main/java/pages/             -> Page Object Model classes (HomePage, SignupLoginPage, CartPage)
│   ├── main/java/utils/             -> BaseTest (driver setup) and ConfigReader (reads config.properties)
│   └── test/java/tests/             -> Test classes (TC01 to TC05)
│   └── test/resources/config.properties -> URL, browser, credentials
├── ManualTestCases/
│   └── Manual_TestCases_Ecommerce.xlsx   -> 15 manual test cases across Registration, Login, Cart, Checkout
├── PostmanCollection/
│   └── Ecommerce_API_Tests.postman_collection.json -> 7 API test requests with assertions
├── SQL/
│   ├── 01_schema_creation.sql       -> Database schema (Users, Products, Cart, Orders, Order_Items)
│   ├── 02_sample_data.sql           -> Sample test data
│   └── 03_test_validation_queries.sql -> Queries used to validate UI data against DB
└── README.md
```

## Modules Covered
| Module | Manual Test Cases | Automated Test Cases |
|---|---|---|
| Registration | MTC_001, MTC_002 | TC01_RegisterUser |
| Login | MTC_003, MTC_004, MTC_005 | TC02_LoginWithInvalidCredentials |
| Product Search | MTC_006, MTC_007 | TC03_SearchProduct |
| Cart | MTC_008, MTC_009, MTC_010 | TC04_AddProductToCart, TC05_RemoveProductFromCart |
| Checkout | MTC_011, MTC_012 | (documented as manual — good talking point for interview) |
| UI/Cross-browser | MTC_013, MTC_014, MTC_015 | — |

## How to Run the Automation Suite
1. Install Java JDK 11+, Maven, and Google Chrome.
2. Open the project folder in IntelliJ IDEA / Eclipse.
3. Run: `mvn test` (this reads `testng.xml` and executes all 5 test classes).
4. WebDriverManager automatically downloads the correct ChromeDriver version — no manual driver setup needed.

## How to Run the API Tests
1. Open Postman.
2. Import `PostmanCollection/Ecommerce_API_Tests.postman_collection.json`.
3. Click "Run Collection" to execute all 7 requests with their assertions.

## How to Use the SQL Scripts
1. Open MySQL Workbench (or any MySQL client).
2. Run `01_schema_creation.sql` to create the database and tables.
3. Run `02_sample_data.sql` to insert sample records.
4. Run queries from `03_test_validation_queries.sql` to practice backend validation.

## Key Testing Concepts Demonstrated
- Page Object Model (POM) design pattern
- Data-driven configuration (config.properties)
- Positive and negative test scenarios
- API response validation (status code, response time, schema/body assertions)
- Backend data integrity validation using SQL joins and aggregate checks
- TestNG suite/test grouping

See **Project_Interview_Guide.pdf** for a full explanation of this project, written specifically to help you explain it confidently in interviews.
