package by.javaguru.yandextests.tests.userTests;

import by.javaguru.yandextests.clients.UserClient;
import by.javaguru.yandextests.models.User;
import by.javaguru.yandextests.utils.BaseTest;
import by.javaguru.yandextests.utils.RandomData;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Step;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Тесты на создание пользователей через API PetStore.
 * Включают позитивные и негативные сценарии с учётом реального поведения API.
 */
public class CreateUserTests extends BaseTest {

    private UserClient userClient;

    /**
     * Настройка клиента UserClient перед каждым тестом.
     */
    @BeforeEach
    @Step("Инициализация UserClient перед тестом")
    public void setup() {
        userClient = new UserClient();
    }

    /**
     * Тест создания одного пользователя с корректными данными.
     */
    @Test
    @Description("Создание одного пользователя через API")
    @Severity(SeverityLevel.CRITICAL)
    public void createUserTest() {
        String username = RandomData.randomString(8);
        User user = new User(RandomData.randomId(), username, "John", "Doe",
                username + "@example.com", "password123", "1234567890", 1);

        var response = createUser(user);
        assertEquals(200, response.getStatusCode(), "Статус код должен быть 200 при корректных данных");
    }

    /**
     * Тест создания нескольких пользователей через массив.
     */
    @Test
    @Description("Создание нескольких пользователей через массив")
    @Severity(SeverityLevel.NORMAL)
    public void createUsersWithArrayTest() {
        User user1 = new User(RandomData.randomId(), RandomData.randomString(8), "Alice", "A",
                "a@example.com", "pass1", "1111111111", 1);
        User user2 = new User(RandomData.randomId(), RandomData.randomString(8), "Bob", "B",
                "b@example.com", "pass2", "2222222222", 1);

        User[] usersArray = new User[]{user1, user2};
        var response = createUsersWithArray(usersArray);
        assertEquals(200, response.getStatusCode(), "Статус код должен быть 200 при добавлении массива пользователей");
    }

    /**
     * Тест создания нескольких пользователей через список.
     */
    @Test
    @Description("Создание нескольких пользователей через список")
    @Severity(SeverityLevel.NORMAL)
    public void createUsersWithListTest() {
        User user1 = new User(RandomData.randomId(), RandomData.randomString(8), "Charlie", "C",
                "c@example.com", "pass1", "3333333333", 1);
        User user2 = new User(RandomData.randomId(), RandomData.randomString(8), "David", "D",
                "d@example.com", "pass2", "4444444444", 1);

        User[] usersArray = new User[]{user1, user2};
        var response = createUsersWithList(usersArray);
        assertEquals(200, response.getStatusCode(), "Статус код должен быть 200 при добавлении списка пользователей");
    }

    /**
     * Попытка создать пользователя с пустым username.
     * Поскольку PetStore API не валидирует, ожидаем 200.
     */
    @Test
    @Description("Попытка создания пользователя с пустым username (API не валидирует, возвращает 200)")
    @Severity(SeverityLevel.MINOR)
    public void createUserWithEmptyUsernameTest() {
        User user = new User(RandomData.randomId(), "", "Jane", "Doe",
                "jane@example.com", "password", "5555555555", 1);

        var response = createUser(user);
        assertEquals(200, response.getStatusCode(), "API возвращает 200 даже при пустом username");
    }

    /**
     * Попытка создать пользователя с некорректным email.
     * API не валидирует email, поэтому код ответа 200.
     */
    @Test
    @Description("Попытка создания пользователя с некорректным email (API не валидирует, возвращает 200)")
    @Severity(SeverityLevel.MINOR)
    public void createUserWithInvalidEmailTest() {
        User user = new User(RandomData.randomId(), RandomData.randomString(6), "Jane", "Doe",
                "invalid-email", "password", "5555555555", 1);

        var response = createUser(user);
        assertEquals(200, response.getStatusCode(), "API возвращает 200 даже при некорректном email");
    }

    /**
     * Попытка создать пользователя с повторяющимся username.
     * API не проверяет уникальность, поэтому код ответа 200.
     */
    @Test
    @Description("Попытка создания пользователя с уже существующим username (API не проверяет уникальность, возвращает 200)")
    @Severity(SeverityLevel.MINOR)
    public void createUserWithDuplicateUsernameTest() {
        String username = RandomData.randomString(8);
        User user1 = new User(RandomData.randomId(), username, "First", "User",
                "first@example.com", "pass1", "1111111111", 1);
        User user2 = new User(RandomData.randomId(), username, "Second", "User",
                "second@example.com", "pass2", "2222222222", 1);

        createUser(user1);

        var response = createUser(user2);
        assertEquals(200, response.getStatusCode(), "API возвращает 200 даже при дублирующемся username");
    }

    @Step("Создание пользователя {user.username}")
    private io.restassured.response.Response createUser(User user) {
        return userClient.createUser(user);
    }

    @Step("Создание пользователей массивом")
    private io.restassured.response.Response createUsersWithArray(User[] users) {
        return userClient.createUsersWithArray(users);
    }

    @Step("Создание пользователей списком")
    private io.restassured.response.Response createUsersWithList(User[] users) {
        return userClient.createUsersWithList(users);
    }
}
