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

/**
 * Тесты на обновление пользователя через API PetStore.
 * Проверяется корректность обновления данных пользователя.
 */
public class UpdateUserTests extends BaseTest {

    private UserClient userClient;

    /**
     * Настройка клиента UserClient перед каждым тестом.
     */
    @BeforeEach
    public void setup() {
        userClient = new UserClient();
    }

    /**
     * Тест на обновление пользователя.
     * Создается пользователь, затем обновляются данные и проверяется корректность изменений.
     */
    @Test
    @Description("Обновление данных пользователя и проверка корректности изменений")
    public void updateUserTest() {
        String username = RandomData.randomString(8);
        int userId = RandomData.randomId();
        User user = new User(userId, username, "David", "Brown",
                username + "@example.com", "password123", "1234567890", 1);

        createUser(user);

        User updatedUser = new User(userId, username, "DavidUpdated", "BrownUpdated",
                username + "@example.com", "newpassword123", "0987654321", 2);

        var responseUpdate = updateUser(username, updatedUser);
        assertEquals(200, responseUpdate.getStatusCode());

        var responseGet = getUser(username);
        assertEquals("DavidUpdated", responseGet.jsonPath().getString("firstName"));
    }

    @Step("Создание пользователя {user.username}")
    private io.restassured.response.Response createUser(User user) {
        return userClient.createUser(user);
    }

    @Step("Обновление пользователя {username}")
    private io.restassured.response.Response updateUser(String username, User user) {
        return userClient.updateUser(username, user);
    }

    @Step("Получение пользователя {username}")
    private io.restassured.response.Response getUser(String username) {
        return userClient.getUser(username);
    }
}
