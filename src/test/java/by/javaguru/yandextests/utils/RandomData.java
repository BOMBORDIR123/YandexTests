package by.javaguru.yandextests.utils;

import io.qameta.allure.Step;

import java.util.Random;
import java.util.UUID;

/**
 * Utility class for generating random test data.
 */
public class RandomData {

    private static final Random random = new Random();

    /**
     * Generates a random integer ID.
     *
     * @return random integer
     */
    @Step("Generate random ID")
    public static int randomId() {
        return random.nextInt(1_000_000);
    }

    /**
     * Generates a random string of given length.
     *
     * @param length length of the string
     * @return random string
     */
    @Step("Generate random string of length {length}")
    public static String randomString(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }

    /**
     * Generates a random email address.
     *
     * @return random email
     */
    @Step("Generate random email")
    public static String randomEmail() {
        return randomString(8) + "@test.com";
    }

    /**
     * Generates a random UUID.
     *
     * @return random UUID string
     */
    @Step("Generate random UUID")
    public static String uuid() {
        return UUID.randomUUID().toString();
    }
}
