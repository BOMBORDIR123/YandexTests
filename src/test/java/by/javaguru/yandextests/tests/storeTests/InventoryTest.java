package by.javaguru.yandextests.tests.storeTests;

import by.javaguru.yandextests.clients.StoreClient;
import by.javaguru.yandextests.utils.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Тестирование получения инвентаря магазина через API PetStore.
 */
public class InventoryTest extends BaseTest {

    private StoreClient storeClient;

    /**
     * Настройка клиента StoreClient перед каждым тестом.
     */
    @BeforeEach
    public void setup() {
        storeClient = new StoreClient();
    }

    /**
     * Проверка корректности получения инвентаря.
     * Убеждаемся, что API возвращает статус 200, инвентарь не пустой и значения >= 0.
     */
    @Test
    @Description("Проверка получения инвентаря магазина через GET /store/inventory")
    public void getInventoryTest() {
        var response = getInventory();

        assertTrue(response.getStatusCode() == 200);

        Map<String, Integer> inventory = response.jsonPath().getMap("");

        assertTrue(!inventory.isEmpty());

        for (Integer value : inventory.values()) {
            assertTrue(value >= 0);
        }
    }

    @Step("Получаем инвентарь магазина")
    private io.restassured.response.Response getInventory() {
        return storeClient.getInventory();
    }
}
