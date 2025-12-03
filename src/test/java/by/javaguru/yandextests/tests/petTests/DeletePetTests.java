package by.javaguru.yandextests.tests.petTests;

import by.javaguru.yandextests.clients.PetClient;
import by.javaguru.yandextests.models.Pet;
import by.javaguru.yandextests.models.Category;
import by.javaguru.yandextests.utils.BaseTest;
import by.javaguru.yandextests.utils.RandomData;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

/**
 * Тесты для проверки функционала удаления питомца через API PetStore.
 */
public class DeletePetTests extends BaseTest {

    private PetClient petClient;
    private long petId;

    /**
     * Подготовка тестовых данных перед каждым тестом.
     * Создается новый питомец для последующего удаления.
     */
    @BeforeEach
    public void setup() {
        petClient = new PetClient();
        petId = RandomData.randomId();
        Pet pet = new Pet(
                petId,
                new Category(0, ""),
                "Max",
                List.of("https://example.com/photo.jpg"),
                List.of(),
                "available"
        );
        var addResponse = sendAddPetRequest(pet);
        assertEquals(200, addResponse.getStatusCode(), "Pet creation failed in setup");
    }

    /**
     * Тест на успешное удаление питомца.
     * Проверяется, что после удаления питомец не доступен.
     */
    @Test
    @Description("Удаление питомца через API и проверка, что он больше не существует")
    public void deletePetTest() {
        var response = sendDeletePetRequest(petId);
        assertEquals(200, response.getStatusCode(), "Pet deletion failed");

        var getResponse = sendGetPetRequest(petId);
        assertEquals(404, getResponse.getStatusCode(), "Deleted pet still exists");
    }

    @Step("Добавляем питомца через API: {pet.name}")
    private io.restassured.response.Response sendAddPetRequest(Pet pet) {
        return petClient.addPet(pet);
    }

    @Step("Удаляем питомца с ID: {petId}")
    private io.restassured.response.Response sendDeletePetRequest(long petId) {
        return petClient.deletePet(petId);
    }

    @Step("Получаем питомца с ID: {petId}")
    private io.restassured.response.Response sendGetPetRequest(long petId) {
        return petClient.getPetById(petId);
    }
}
