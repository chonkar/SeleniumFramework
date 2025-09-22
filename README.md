
# Selenium Framework

This is a Selenium framework using Java, Maven, TestNG, and the Page Object Model design pattern.

## How to run the tests

1.  **Prerequisites:**
    *   Java 11 or higher installed.
    *   Apache Maven installed.

2.  **Build the project:**
    Open a terminal or command prompt, navigate to the `selenium-framework` directory, and run the following command to build the project and download the dependencies:
    ```
    mvn clean install
    ```

3.  **Run the tests:**
    You can run the tests by executing the following command from the `selenium-framework` directory:
    ```
    mvn test
    ```

4.  **View the reports:**
    After the tests have finished, you can find the test report at `extent-reports/extent-report.html`.

## Configuration

You can change the browser by editing the `src/test/resources/config.properties` file.

