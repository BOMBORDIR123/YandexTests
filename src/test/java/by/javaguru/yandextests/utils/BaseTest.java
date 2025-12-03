package by.javaguru.yandextests.utils;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public abstract class BaseTest {

    @BeforeAll
    public static void setUp() {
        initBaseURI();
    }

    @Step("Initialize RestAssured base URI from test-config.properties")
    private static void initBaseURI() {
        Properties properties = new Properties();
        try (InputStream input = BaseTest.class.getClassLoader()
                .getResourceAsStream("test-config.properties")) {

            if (input == null) {
                throw new RuntimeException("Unable to find test-config.properties");
            }

            properties.load(input);
            String baseUrl = properties.getProperty("baseUrl");
            if (baseUrl == null || baseUrl.isEmpty()) {
                throw new RuntimeException("baseUrl property is missing in test-config.properties");
            }

            RestAssured.baseURI = baseUrl;

        } catch (IOException e) {
            throw new RuntimeException("Failed to load test-config.properties", e);
        }
    }
}
