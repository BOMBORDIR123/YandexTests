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
 * Тесты на получение информации о пользователе через API PetStore.
 * Проверяется успешное создание пользователя и корректное получение данных по username.
 */
public class ReadUserTests extends BaseTest {

    private UserClient userClient;

    /**
     * Настройка клиента UserClient перед каждым тестом.
     */
    @BeforeEach
    public void setup() {
        userClient = new UserClient();
    }

    /**
     * Тест на получение пользователя по username.
     * Создается пользователь, затем проверяется успешное получение данных.
     */
    @Test
    @Description("Получение пользователя по username и проверка корректности данных")
    public void getUserTest() {
        String username = RandomData.randomString(8);
        User user = new User(RandomData.randomId(), username, "John", "Doe",
                username + "@example.com", "password123", "1234567890", 1);

        createUser(user);

        var response = getUser(username);
        assertEquals(200, response.getStatusCode());
        assertEquals(username, response.jsonPath().getString("username"));
    }

    @Step("Создание пользователя {user.username}")
    private io.restassured.response.Response createUser(User user) {
        return userClient.createUser(user);
    }

    @Step("Получение пользователя {username}")
    private io.restassured.response.Response getUser(String username) {
        return userClient.getUser(username);
    }
}
