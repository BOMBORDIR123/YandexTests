package by.javaguru.yandextests.clients;

import by.javaguru.yandextests.models.User;
import by.javaguru.yandextests.utils.JsonUtils;
import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

/**
 * REST-клиент для работы с ресурсом User в Swagger Petstore.
 * Поддерживает CRUD операции, логин и логаут пользователей.
 */
public class UserClient {

    private static final String BASE_PATH = "/user";

    /**
     * Создает одного пользователя.
     *
     * @param user объект User
     * @return ответ сервера
     */
    @Step("Create user: {user.username}")
    public Response createUser(User user) {
        return given()
                .contentType(ContentType.JSON)
                .body(JsonUtils.toJson(user))
                .when()
                .post(BASE_PATH)
                .then()
                .extract().response();
    }

    /**
     * Создает несколько пользователей из массива.
     *
     * @param users массив пользователей
     * @return ответ сервера
     */
    @Step("Create users with array, count: {users.length}")
    public Response createUsersWithArray(User[] users) {
        return given()
                .contentType(ContentType.JSON)
                .body(JsonUtils.toJson(users))
                .when()
                .post(BASE_PATH + "/createWithArray")
                .then()
                .extract().response();
    }

    /**
     * Создает несколько пользователей из списка (технически массив User[]).
     *
     * @param users массив пользователей
     * @return ответ сервера
     */
    @Step("Create users with list, count: {users.length}")
    public Response createUsersWithList(User[] users) {
        return given()
                .contentType(ContentType.JSON)
                .body(JsonUtils.toJson(users))
                .when()
                .post(BASE_PATH + "/createWithList")
                .then()
                .extract().response();
    }

    /**
     * Получает пользователя по имени.
     *
     * @param username имя пользователя
     * @return ответ сервера
     */
    @Step("Get user by username: {username}")
    public Response getUser(String username) {
        return given()
                .when()
                .get(BASE_PATH + "/" + username)
                .then()
                .extract().response();
    }

    /**
     * Обновляет пользователя по имени.
     *
     * @param username имя пользователя
     * @param user объект с новыми данными
     * @return ответ сервера
     */
    @Step("Update user: {username}")
    public Response updateUser(String username, User user) {
        return given()
                .contentType(ContentType.JSON)
                .body(JsonUtils.toJson(user))
                .when()
                .put(BASE_PATH + "/" + username)
                .then()
                .extract().response();
    }

    /**
     * Удаляет пользователя по имени.
     *
     * @param username имя пользователя
     * @return ответ сервера
     */
    @Step("Delete user: {username}")
    public Response deleteUser(String username) {
        return given()
                .when()
                .delete(BASE_PATH + "/" + username)
                .then()
                .extract().response();
    }

    /**
     * Логин пользователя.
     *
     * @param username имя пользователя
     * @param password пароль
     * @return ответ сервера
     */
    @Step("Login user: {username}")
    public Response loginUser(String username, String password) {
        return given()
                .queryParam("username", username)
                .queryParam("password", password)
                .when()
                .get(BASE_PATH + "/login")
                .then()
                .extract().response();
    }

    /**
     * Логаут текущего пользователя.
     *
     * @return ответ сервера
     */
    @Step("Logout current user")
    public Response logoutUser() {
        return given()
                .when()
                .get(BASE_PATH + "/logout")
                .then()
                .extract().response();
    }
}
