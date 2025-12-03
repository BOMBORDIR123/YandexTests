package by.javaguru.yandextests.tests.petTests;

import by.javaguru.yandextests.clients.PetClient;
import by.javaguru.yandextests.models.Pet;
import by.javaguru.yandextests.utils.BaseTest;
import by.javaguru.yandextests.utils.RandomData;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Тесты для получения информации о питомцах через API PetStore.
 * Включает получение питомца по ID и поиск питомцев по статусу.
 */
public class GetPetTests extends BaseTest {

    private PetClient petClient;
    private long petId;

    /**
     * Подготовка тестовых данных перед каждым тестом.
     * Создается новый питомец для последующего получения.
     */
    @BeforeEach
    public void setup() {
        petClient = new PetClient();
        petId = RandomData.randomId();
        Pet pet = new Pet(
                petId,
                null,
                "Charlie",
                List.of("https://example.com/photo.jpg"),
                null,
                "available"
        );
        sendAddPetRequest(pet);
    }

    /**
     * Тест на получение питомца по ID.
     * Проверяется, что данные питомца соответствуют ожиданиям.
     */
    @Test
    @Description("Получение питомца по ID через API")
    public void getPetByIdTest() {
        var response = sendGetPetRequest(petId);
        assertEquals(200, response.getStatusCode());
        assertEquals("Charlie", response.jsonPath().getString("name"));
        assertEquals("available", response.jsonPath().getString("status"));
    }

    /**
     * Тест на поиск питомцев по статусу "available".
     * Проверяется, что возвращается непустой список.
     */
    @Test
    @Description("Поиск питомцев по статусу 'available'")
    public void findPetsByStatusTest() {
        var response = sendFindPetsByStatusRequest("available");
        assertEquals(200, response.getStatusCode());
        List<?> pets = response.jsonPath().getList("");
        assertTrue(pets.size() > 0);
    }

    @Step("Добавляем питомца через API: {pet.name}")
    private void sendAddPetRequest(Pet pet) {
        petClient.addPet(pet);
    }

    @Step("Получаем питомца с ID: {petId}")
    private io.restassured.response.Response sendGetPetRequest(long petId) {
        return petClient.getPetById(petId);
    }

    @Step("Находим питомцев по статусу: {status}")
    private io.restassured.response.Response sendFindPetsByStatusRequest(String status) {
        return petClient.findPetsByStatus(status);
    }
}
