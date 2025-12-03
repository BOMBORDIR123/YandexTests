package by.javaguru.yandextests.tests.petTests;

import by.javaguru.yandextests.clients.PetClient;
import by.javaguru.yandextests.models.Category;
import by.javaguru.yandextests.models.Pet;
import by.javaguru.yandextests.models.Tag;
import by.javaguru.yandextests.utils.BaseTest;
import by.javaguru.yandextests.utils.RandomData;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Step;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Набор тестов для проверки функционала добавления нового питомца в систему PetStore.
 */
public class AddPetTests extends BaseTest {

    private PetClient petClient;

    /**
     * Инициализация PetClient перед выполнением каждого теста.
     */
    @BeforeEach
    @Step("Инициализация PetClient перед тестом")
    public void setup() {
        petClient = new PetClient();
    }

    /**
     * Тест на успешное добавление нового питомца через API.
     */
    @Test
    @Description("Создание нового питомца через API и проверка имени и статуса питомца")
    @Severity(SeverityLevel.CRITICAL)
    public void addNewPetTest() {
        Pet pet = new Pet(
                RandomData.randomId(),
                new Category(RandomData.randomId(), "Dogs"),
                "Buddy",
                List.of("https://example.com/photo1.jpg"),
                List.of(new Tag(RandomData.randomId(), "friendly")),
                "available"
        );

        var response = sendAddPetRequest(pet);

        assertEquals(200, response.getStatusCode(), "Статус код должен быть 200");
        assertEquals("Buddy", response.jsonPath().getString("name"), "Имя питомца не совпадает");
        assertEquals("available", response.jsonPath().getString("status"), "Статус питомца не совпадает");
    }

    /**
     * Попытка добавить питомца с пустым именем.
     */
    @Test
    @Description("Попытка добавить питомца с пустым именем, проверка, что API принял данные")
    @Severity(SeverityLevel.NORMAL)
    public void noAddPetWithEmptyName() {
        Pet pet = new Pet(
                RandomData.randomId(),
                new Category(RandomData.randomId(), "Cats"),
                "",
                List.of("https://example.com/photo1.jpg"),
                List.of(new Tag(RandomData.randomId(), "sleepy")),
                "available"
        );

        var response = sendAddPetRequest(pet);

        assertEquals(200, response.getStatusCode(), "API возвращает 200 даже при пустом имени");
        assertEquals("", response.jsonPath().getString("name"), "Имя питомца совпадает с переданным");
    }

    /**
     * Попытка добавить питомца с некорректным статусом.
     */
    @Test
    @Description("Попытка добавить питомца с некорректным статусом, проверка, что API принял данные")
    @Severity(SeverityLevel.NORMAL)
    public void noAddPetWithInvalidStatus() {
        Pet pet = new Pet(
                RandomData.randomId(),
                new Category(RandomData.randomId(), "Dogs"),
                "Rocky",
                List.of("https://example.com/photo2.jpg"),
                List.of(new Tag(RandomData.randomId(), "angry")),
                "sleeping"
        );

        var response = sendAddPetRequest(pet);

        assertEquals(200, response.getStatusCode(), "API возвращает 200 даже при некорректном статусе");
        assertEquals("sleeping", response.jsonPath().getString("status"), "Статус питомца совпадает с переданным");
    }

    /**
     * Попытка добавить питомца без фотографий.
     */
    @Test
    @Description("Попытка добавить питомца без фотографий, проверка, что API принял данные")
    @Severity(SeverityLevel.MINOR)
    public void noAddPetWithoutPhotoUrls() {
        Pet pet = new Pet(
                RandomData.randomId(),
                new Category(RandomData.randomId(), "Birds"),
                "Tweety",
                List.of(),
                List.of(new Tag(RandomData.randomId(), "cute")),
                "available"
        );

        var response = sendAddPetRequest(pet);

        assertEquals(200, response.getStatusCode(), "API возвращает 200 даже без фото");
        assertEquals(0, response.jsonPath().getList("photoUrls").size(), "Список фото пустой");
    }

    /**
     * Попытка добавить питомца без категории.
     */
    @Test
    @Description("Попытка добавить питомца без категории, проверка, что API принял данные")
    @Severity(SeverityLevel.MINOR)
    public void noAddPetWithoutCategory() {
        Pet pet = new Pet(
                RandomData.randomId(),
                null,
                "Max",
                List.of("https://example.com/photo3.jpg"),
                List.of(new Tag(RandomData.randomId(), "playful")),
                "available"
        );

        var response = sendAddPetRequest(pet);

        assertEquals(200, response.getStatusCode(), "API возвращает 200 даже без категории");
        assertNull((Long) response.jsonPath().get("category"), "Категория отсутствует в ответе");
    }

    /**
     * Отправка запроса на добавление питомца через API.
     *
     * @param pet Питомец для добавления
     * @return Ответ API
     */
    @Step("Добавляем питомца через API: {pet.name}")
    private io.restassured.response.Response sendAddPetRequest(Pet pet) {
        return petClient.addPet(pet);
    }
}
