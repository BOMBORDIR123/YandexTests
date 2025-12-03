package by.javaguru.yandextests.tests.petTests;

import by.javaguru.yandextests.clients.PetClient;
import by.javaguru.yandextests.models.Pet;
import by.javaguru.yandextests.utils.BaseTest;
import by.javaguru.yandextests.utils.RandomData;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Тест на загрузку изображения для питомца через API PetStore.
 */
public class UploadPetImageTests extends BaseTest {

    private PetClient petClient;
    private long petId;

    /**
     * Подготовка тестовых данных перед каждым тестом.
     * Создается новый питомец для последующего добавления изображения.
     */
    @BeforeEach
    public void setup() {
        petClient = new PetClient();
        petId = RandomData.randomId();
        Pet pet = new Pet(
                petId,
                null,
                "ImagePet",
                List.of("https://example.com/photo.jpg"),
                null,
                "available"
        );
        addPet(pet);
    }

    /**
     * Тест на загрузку изображения для питомца.
     * Проверяется, что API возвращает статус 200.
     */
    @Test
    @Description("Загрузка изображения для питомца через POST /pet/{petId}/uploadImage")
    public void uploadPetImageTest() {
        File image = new File("src/test/resources/test-image.jpg");
        var response = uploadPetImage(petId, image, "Test image upload");
        assertEquals(200, response.getStatusCode());
    }

    @Step("Добавляем питомца через API: {pet.name}")
    private void addPet(Pet pet) {
        petClient.addPet(pet);
    }

    @Step("Загружаем изображение для питомца с ID: {petId}")
    private io.restassured.response.Response uploadPetImage(long petId, File image, String additionalMetadata) {
        return petClient.uploadPetImage(petId, image, additionalMetadata);
    }
}
