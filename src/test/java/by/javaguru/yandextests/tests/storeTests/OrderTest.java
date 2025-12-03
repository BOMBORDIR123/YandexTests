package by.javaguru.yandextests.tests.storeTests;

import by.javaguru.yandextests.clients.StoreClient;
import by.javaguru.yandextests.models.Order;
import by.javaguru.yandextests.utils.BaseTest;
import by.javaguru.yandextests.utils.RandomData;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Тестирование операций с заказами (Orders) через API PetStore.
 * CRUD операции: создание, получение и удаление заказов.
 */
public class OrderTest extends BaseTest {

    private StoreClient storeClient;
    private long orderId;

    /**
     * Настройка клиента StoreClient перед каждым тестом.
     */
    @BeforeEach
    public void setup() {
        storeClient = new StoreClient();
        orderId = RandomData.randomId();
    }

    /**
     * Тест на создание и получение заказа.
     * Проверяется, что заказ создается с правильным ID и статусом.
     */
    @Test
    @Description("Создание заказа и проверка получения его по ID")
    public void placeAndGetOrderTest() {
        Order order = new Order(
                orderId,
                RandomData.randomId(),
                2,
                OffsetDateTime.now(),
                "placed",
                true
        );

        var responsePlace = placeOrder(order);
        assertEquals(200, responsePlace.getStatusCode());
        assertEquals(orderId, responsePlace.jsonPath().getLong("id"));

        var responseGet = getOrderById(orderId);
        assertEquals(200, responseGet.getStatusCode());
        assertEquals("placed", responseGet.jsonPath().getString("status"));
    }

    /**
     * Тест на удаление заказа.
     * Проверяется успешное удаление и недоступность заказа после удаления.
     */
    @Test
    @Description("Удаление заказа и проверка, что его больше нельзя получить")
    public void deleteOrderTest() {
        Order order = new Order(
                orderId,
                RandomData.randomId(),
                1,
                OffsetDateTime.now(),
                "placed",
                false
        );
        placeOrder(order);

        var responseDelete = deleteOrder(orderId);
        assertEquals(200, responseDelete.getStatusCode());

        var responseGet = getOrderById(orderId);
        assertEquals(404, responseGet.getStatusCode());
    }

    @Step("Создаем заказ с ID: {order.id}")
    private io.restassured.response.Response placeOrder(Order order) {
        return storeClient.placeOrder(order);
    }

    @Step("Получаем заказ по ID: {orderId}")
    private io.restassured.response.Response getOrderById(long orderId) {
        return storeClient.getOrderById(orderId);
    }

    @Step("Удаляем заказ по ID: {orderId}")
    private io.restassured.response.Response deleteOrder(long orderId) {
        return storeClient.deleteOrder(orderId);
    }
}
