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
 * Тесты на удаление пользователя через API PetStore.
 * Проверяется успешное удаление и недоступность пользователя после удаления.
 */
public class DeleteUserTests extends BaseTest {

    private UserClient userClient;

    /**
     * Настройка клиента UserClient перед каждым тестом.
     */
    @BeforeEach
    public void setup() {
        userClient = new UserClient();
    }

    /**
     * Тест на удаление пользователя.
     * Создается пользователь, затем он удаляется и проверяется, что получить его уже нельзя.
     */
    @Test
    @Description("Удаление пользователя через API и проверка, что пользователь больше недоступен")
    public void deleteUserTest() {
        String username = RandomData.randomString(8);
        User user = new User(RandomData.randomId(), username, "Alice", "Smith",
                username + "@example.com", "password123", "9876543210", 1);

        createUser(user);

        var responseDelete = deleteUser(username);
        assertEquals(200, responseDelete.getStatusCode());

        var responseGet = getUser(username);
        assertEquals(404, responseGet.getStatusCode());
    }

    @Step("Создание пользователя {user.username}")
    private io.restassured.response.Response createUser(User user) {
        return userClient.createUser(user);
    }

    @Step("Удаление пользователя {username}")
    private io.restassured.response.Response deleteUser(String username) {
        return userClient.deleteUser(username);
    }

    @Step("Получение пользователя {username}")
    private io.restassured.response.Response getUser(String username) {
        return userClient.getUser(username);
    }
}
