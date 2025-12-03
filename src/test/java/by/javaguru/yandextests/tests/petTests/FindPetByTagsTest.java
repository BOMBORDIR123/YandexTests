package by.javaguru.yandextests.tests.petTests;

import by.javaguru.yandextests.utils.BaseTest;
import io.qameta.allure.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

/**
 * Тесты для проверки работы эндпоинта {@code GET /pet/findByTags}.
 */
@Epic("Petstore API Tests")
@Feature("Pet Endpoints")
public class FindPetByTagsTest extends BaseTest {

    /**
     * Поиск питомцев по существующим тегам.
     * <p>
     * Проверяет, что каждый найденный питомец имеет хотя бы один из указанных тегов.
     * Ожидаемый статус ответа: 200 OK.
     * </p>
     */
    @Test
    @Story("Find pets by valid tags")
    @Description("Проверяет, что поиск по существующим тегам возвращает список питомцев с соответствующими тегами.")
    @Severity(SeverityLevel.CRITICAL)
    public void shouldFindPetsByValidTags() {
        String tags = "dog,cat";

        Response response = RestAssured.given()
                .queryParam("tags", tags)
                .get("/pet/findByTags");

        assertThat(response.statusCode(), is(200));
        response.jsonPath().getList("").forEach(pet -> {
            var petTags = ((List<?>) ((Map<?, ?>) pet).get("tags"));
            boolean hasTag = petTags.stream()
                    .anyMatch(t -> tags.contains(((Map<?, ?>) t).get("name").toString()));
            assertThat(hasTag, is(true));
        });
    }

    /**
     * Поиск питомцев по несуществующему тегу.
     * <p>
     * Проверяет, что API возвращает пустой список при запросе несуществующего тега.
     * Ожидаемый статус ответа: 200 OK.
     * </p>
     */
    @Test
    @Story("Find pets by unknown tag")
    @Description("Проверяет, что поиск по несуществующему тегу возвращает пустой список.")
    @Severity(SeverityLevel.NORMAL)
    public void shouldReturnEmptyListForUnknownTag() {
        String tags = "unknowntag123";

        Response response = RestAssured.given()
                .queryParam("tags", tags)
                .get("/pet/findByTags");

        assertThat(response.statusCode(), is(200));
        assertThat(response.jsonPath().getList(""), is(empty()));
    }

    /**
     * Поиск питомцев по валидным тегам с проверкой каждого питомца.
     * <p>
     * Проверяет, что список питомцев не пуст и каждый питомец содержит хотя бы один из тегов.
     * Ожидаемый статус ответа: 200 OK.
     * </p>
     */
    @Test
    @Story("Find pets by valid tags")
    @Description("Проверяет, что поиск по существующим тегам возвращает непустой список питомцев с тегами.")
    @Severity(SeverityLevel.CRITICAL)
    public void shouldReturnPetsForValidTags() {
        String tags = "dog,cat";

        Response response = RestAssured.given()
                .queryParam("tags", tags)
                .get("/pet/findByTags");

        assertThat(response.statusCode(), is(200));
        List<Map<String, Object>> pets = response.jsonPath().getList("");
        assertThat(pets, is(not(empty())));

        for (Map<String, Object> pet : pets) {
            List<Map<String, Object>> petTags = (List<Map<String, Object>>) pet.get("tags");
            boolean hasTag = petTags.stream()
                    .anyMatch(t -> tags.contains(t.get("name").toString()));
            assertThat(hasTag, is(true));
        }
    }

    /**
     * Поиск питомцев по тегу, которого нет в системе.
     * <p>
     * Проверяет, что возвращается пустой список.
     * Ожидаемый статус ответа: 200 OK.
     * </p>
     */
    @Test
    @Story("Find pets by nonexistent tag")
    @Description("Проверяет, что поиск по тегу, которого нет в системе, возвращает пустой список.")
    @Severity(SeverityLevel.NORMAL)
    public void shouldReturnEmptyForNonexistentTags() {
        String tags = "unicorn";

        Response response = RestAssured.given()
                .queryParam("tags", tags)
                .get("/pet/findByTags");

        assertThat(response.statusCode(), is(200));
        List<?> pets = response.jsonPath().getList("");
        assertThat(pets, is(empty()));
    }

    /**
     * Передача пустого тега.
     * <p>
     * Проверяет, что API корректно обрабатывает пустой тег.
     * Возможный статус ответа: 200 OK или 400 Bad Request.
     * </p>
     */
    @Test
    @Story("Find pets by empty tag")
    @Description("Проверяет поведение API при передаче пустого тега.")
    @Severity(SeverityLevel.MINOR)
    public void shouldHandleEmptyTag() {
        String tags = "";

        Response response = RestAssured.given()
                .queryParam("tags", tags)
                .get("/pet/findByTags");

        assertThat(response.statusCode(), anyOf(is(200), is(400)));
    }

    /**
     * Передача некорректного формата тега (спецсимволы, числа).
     * <p>
     * Проверяет, что API корректно обрабатывает некорректные значения и возвращает пустой список.
     * Ожидаемый статус ответа: 200 OK.
     * </p>
     */
    @Test
    @Story("Find pets by invalid tag format")
    @Description("Проверяет поведение API при передаче некорректного формата тега.")
    @Severity(SeverityLevel.NORMAL)
    public void shouldHandleInvalidTagFormat() {
        String tags = "123!@#";

        Response response = RestAssured.given()
                .queryParam("tags", tags)
                .get("/pet/findByTags");

        assertThat(response.statusCode(), is(200));
        List<?> pets = response.jsonPath().getList("");
        assertThat(pets, is(empty()));
    }
}
