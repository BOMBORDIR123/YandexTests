package by.javaguru.yandextests.clients;

import by.javaguru.yandextests.models.Order;
import by.javaguru.yandextests.utils.JsonUtils;
import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

/**
 * REST-клиент для работы с ресурсом Store в Swagger Petstore.
 * Поддерживает операции с заказами и получение инвентаря.
 */
public class StoreClient {

    private static final String BASE_PATH = "/store";

    /**
     * Получает информацию о текущем инвентаре.
     *
     * @return ответ сервера
     */
    @Step("Get store inventory")
    public Response getInventory() {
        return given()
                .when()
                .get(BASE_PATH + "/inventory")
                .then()
                .extract().response();
    }

    /**
     * Размещает заказ на питомца.
     *
     * @param order объект Order
     * @return ответ сервера
     */
    @Step("Place order with id: {order.id} for petId: {order.petId}")
    public Response placeOrder(Order order) {
        return given()
                .contentType(ContentType.JSON)
                .body(JsonUtils.toJson(order))
                .when()
                .post(BASE_PATH + "/order")
                .then()
                .extract().response();
    }

    /**
     * Получает заказ по его идентификатору.
     *
     * @param orderId идентификатор заказа
     * @return ответ сервера
     */
    @Step("Get order by ID: {orderId}")
    public Response getOrderById(long orderId) {
        return given()
                .when()
                .get(BASE_PATH + "/order/" + orderId)
                .then()
                .extract().response();
    }

    /**
     * Удаляет заказ по его идентификатору.
     *
     * @param orderId идентификатор заказа
     * @return ответ сервера
     */
    @Step("Delete order by ID: {orderId}")
    public Response deleteOrder(long orderId) {
        return given()
                .when()
                .delete(BASE_PATH + "/order/" + orderId)
                .then()
                .extract().response();
    }
}
