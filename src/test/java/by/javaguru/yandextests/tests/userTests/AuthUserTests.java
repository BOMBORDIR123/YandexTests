package by.javaguru.yandextests.tests.userTests;

import by.javaguru.yandextests.clients.UserClient;
import by.javaguru.yandextests.models.User;
import by.javaguru.yandextests.utils.BaseTest;
import by.javaguru.yandextests.utils.RandomData;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Тестирование операций аутентификации пользователя через API PetStore.
 */
public class AuthUserTests extends BaseTest {

    private UserClient userClient;

    /**
     * Настройка клиента UserClient перед каждым тестом.
     */
    @BeforeEach
    public void setup() {
        userClient = new UserClient();
    }

    /**
     * Тест на вход пользователя (login).
     * Проверяется успешный вход и получение токена.
     */
    @Test
    @Description("Проверка успешного входа пользователя и получения токена")
    public void loginUserTest() {
        String username = RandomData.randomString(8);
        String password = "password123";
        User user = new User(RandomData.randomId(), username, "Bob", "Johnson",
                username + "@example.com", password, "1234567890", 1);
        createUser(user);

        var response = loginUser(username, password);
        assertEquals(200, response.getStatusCode());
        String token = response.getBody().asString();
        assertTrue(token != null && !token.isEmpty());
    }

    /**
     * Тест на выход пользователя (logout).
     * Проверяется успешный выход из системы.
     */
    @Test
    @Description("Проверка успешного выхода пользователя")
    public void logoutUserTest() {
        String username = RandomData.randomString(8);
        String password = "password123";
        User user = new User(RandomData.randomId(), username, "Carol", "White",
                username + "@example.com", password, "1234567890", 1);
        createUser(user);
        loginUser(username, password);

        var response = logoutUser();
        assertEquals(200, response.getStatusCode());
    }

    @Step("Создаем пользователя {user.username}")
    private void createUser(User user) {
        userClient.createUser(user);
    }

    @Step("Входим пользователем {username}")
    private io.restassured.response.Response loginUser(String username, String password) {
        return userClient.loginUser(username, password);
    }

    @Step("Выходим из системы")
    private io.restassured.response.Response logoutUser() {
        return userClient.logoutUser();
    }
}
