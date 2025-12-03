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

/**
 * Тесты для обновления информации о питомцах через API PetStore.
 * Включает обновление полного объекта Pet и частичное обновление через форму.
 */
public class UpdatePetTests extends BaseTest {

    private PetClient petClient;
    private long petId;

    /**
     * Подготовка тестовых данных перед каждым тестом.
     * Создается новый питомец для последующего обновления.
     */
    @BeforeEach
    public void setup() {
        petClient = new PetClient();
        petId = RandomData.randomId();
        Pet pet = new Pet(
                petId,
                null,
                "Rocky",
                List.of("https://example.com/photo.jpg"),
                null,
                "available"
        );
        addPet(pet);
    }

    /**
     * Тест на обновление полного объекта Pet.
     * Проверяется, что обновленные данные сохранены.
     */
    @Test
    @Description("Обновление питомца через PUT /pet")
    public void updatePetTest() {
        Pet updatedPet = new Pet(
                petId,
                null,
                "RockyUpdated",
                List.of("https://example.com/photo_updated.jpg"),
                null,
                "sold"
        );
        var response = updatePet(updatedPet);
        assertEquals(200, response.getStatusCode());
        assertEquals("RockyUpdated", response.jsonPath().getString("name"));
        assertEquals("sold", response.jsonPath().getString("status"));
    }

    /**
     * Тест на обновление питомца через форму.
     * Проверяется, что имя и статус питомца обновлены.
     */
    @Test
    @Description("Обновление питомца через форму POST /pet/{petId}")
    public void updatePetWithFormDataTest() {
        var response = updatePetWithForm(petId, "FormPetUpdated", "sold");
        assertEquals(200, response.getStatusCode());

        var getResponse = getPetById(petId);
        assertEquals("FormPetUpdated", getResponse.jsonPath().getString("name"));
        assertEquals("sold", getResponse.jsonPath().getString("status"));
    }

    @Step("Добавляем питомца через API: {pet.name}")
    private void addPet(Pet pet) {
        petClient.addPet(pet);
    }

    @Step("Обновляем питомца через API: {pet.name}")
    private io.restassured.response.Response updatePet(Pet pet) {
        return petClient.updatePet(pet);
    }

    @Step("Обновляем питомца через форму: {name}, статус: {status}")
    private io.restassured.response.Response updatePetWithForm(long petId, String name, String status) {
        return petClient.updatePetWithForm(petId, name, status);
    }

    @Step("Получаем питомца с ID: {petId}")
    private io.restassured.response.Response getPetById(long petId) {
        return petClient.getPetById(petId);
    }
}
