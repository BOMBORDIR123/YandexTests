package by.javaguru.yandextests.clients;

import by.javaguru.yandextests.models.Pet;
import by.javaguru.yandextests.utils.JsonUtils;
import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.io.File;

import static io.restassured.RestAssured.given;

/**
 * REST-клиент для работы с ресурсом Pet в Swagger Petstore.
 * Поддерживает CRUD операции, поиск по статусу, обновление формы и загрузку изображений.
 */
public class PetClient {

    private static final String BASE_PATH = "/pet";

    /**
     * Создаёт нового питомца.
     *
     * @param pet объект Pet
     * @return ответ сервера
     */
    @Step("Add new pet with id: {pet.id} and name: {pet.name}")
    public Response addPet(Pet pet) {
        return given()
                .contentType(ContentType.JSON)
                .body(JsonUtils.toJson(pet))
                .when()
                .post(BASE_PATH)
                .then()
                .extract().response();
    }

    /**
     * Обновляет существующего питомца.
     *
     * @param pet объект Pet с изменениями
     * @return ответ сервера
     */
    @Step("Update pet with id: {pet.id}")
    public Response updatePet(Pet pet) {
        return given()
                .contentType(ContentType.JSON)
                .body(JsonUtils.toJson(pet))
                .when()
                .put(BASE_PATH)
                .then()
                .extract().response();
    }

    /**
     * Получает питомца по его ID.
     *
     * @param petId идентификатор питомца
     * @return ответ сервера
     */
    @Step("Get pet by ID: {petId}")
    public Response getPetById(long petId) {
        return given()
                .when()
                .get(BASE_PATH + "/" + petId)
                .then()
                .extract().response();
    }

    /**
     * Удаляет питомца по его ID.
     *
     * @param petId идентификатор питомца
     * @return ответ сервера
     */
    @Step("Delete pet by ID: {petId}")
    public Response deletePet(long petId) {
        return given()
                .when()
                .delete(BASE_PATH + "/" + petId)
                .then()
                .extract().response();
    }

    /**
     * Находит питомцев по статусу.
     *
     * @param status статус питомца (available, pending, sold)
     * @return ответ сервера
     */
    @Step("Find pets by status: {status}")
    public Response findPetsByStatus(String status) {
        return given()
                .queryParam("status", status)
                .when()
                .get(BASE_PATH + "/findByStatus")
                .then()
                .extract().response();
    }

    /**
     * Обновляет данные питомца через форму (name и status).
     *
     * @param petId  идентификатор питомца
     * @param name   новое имя питомца
     * @param status новый статус питомца
     * @return ответ сервера
     */
    @Step("Update pet with form: ID={petId}, name={name}, status={status}")
    public Response updatePetWithForm(long petId, String name, String status) {
        return given()
                .contentType(ContentType.URLENC)
                .formParam("name", name)
                .formParam("status", status)
                .when()
                .post(BASE_PATH + "/" + petId)
                .then()
                .extract().response();
    }

    /**
     * Загружает изображение для питомца.
     *
     * @param petId              идентификатор питомца
     * @param file               файл изображения
     * @param additionalMetadata дополнительная информация
     * @return ответ сервера
     */
    @Step("Upload image for pet ID={petId}, file={file.name}")
    public Response uploadPetImage(long petId, File file, String additionalMetadata) {
        return given()
                .multiPart("file", file)
                .multiPart("additionalMetadata", additionalMetadata)
                .when()
                .post(BASE_PATH + "/" + petId + "/uploadImage")
                .then()
                .extract().response();
    }
}
