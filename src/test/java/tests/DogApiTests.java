package tests;

import base.BaseTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import utils.Routes;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.*;

public class DogApiTests extends BaseTest {

    @Test
    @DisplayName("Deve listar todas as raças com sucesso")
    public void shouldListAllBreedsSuccessfully() {
        Map<String, List<String>> breeds =
                given()
                        .contentType(ContentType.JSON)
                        .log().all()
                        .when()
                        .get(Routes.BREEDS_LIST)
                        .then()
                        .log().all()
                        .statusCode(200)
                        .body("status", equalTo("success"))
                        .extract()
                        .jsonPath()
                        .getMap("message");

        assertNotNull(breeds, "O mapa de raças não deve ser nulo.");
        assertFalse(breeds.isEmpty(), "O mapa de raças não deve estar vazio.");
        assertTrue(breeds.containsKey("hound"), "Deveria conter a raça 'hound'.");
        assertTrue(breeds.containsKey("bulldog"), "Deveria conter a raça 'bulldog'.");
        assertTrue(breeds.containsKey("retriever"), "Deveria conter a raça 'retriever'.");
    }

    @Test
    @DisplayName("Deve retornar imagens de uma raça válida")
    public void shouldReturnImagesFromValidBreed() {
        List<String> images =
                given()
                        .contentType(ContentType.JSON)
                        .log().all()
                        .when()
                        .get(String.format(Routes.BREED_IMAGES, "hound"))
                        .then()
                        .log().all()
                        .statusCode(200)
                        .body("status", equalTo("success"))
                        .extract()
                        .jsonPath()
                        .getList("message");

        assertNotNull(images, "A lista de imagens não deve ser nula.");
        assertFalse(images.isEmpty(), "A lista de imagens não deve estar vazia.");
        assertTrue(
                images.stream().allMatch(url -> url.startsWith("https://images.dog.ceo/")),
                "Todas as URLs devem começar com https://images.dog.ceo/"
        );
    }

    @Test
    @DisplayName("Deve retornar uma imagem aleatória")
    public void shouldReturnRandomDogImage() {
        String imageUrl =
                given()
                        .contentType(ContentType.JSON)
                        .log().all()
                        .when()
                        .get(Routes.RANDOM_IMAGE)
                        .then()
                        .log().all()
                        .statusCode(200)
                        .body("status", equalTo("success"))
                        .extract()
                        .jsonPath()
                        .getString("message");

        assertNotNull(imageUrl, "A URL da imagem não deve ser nula.");
        assertFalse(imageUrl.isBlank(), "A URL da imagem não deve estar em branco.");
        assertTrue(
                imageUrl.startsWith("https://images.dog.ceo/"),
                "A URL da imagem deve começar com https://images.dog.ceo/"
        );
    }

    @Test
    @DisplayName("Deve tratar busca por raça inválida")
    public void shouldHandleInvalidBreedGracefully() {
        String responseBody =
                given()
                        .contentType(ContentType.JSON)
                        .log().all()
                        .when()
                        .get(String.format(Routes.BREED_IMAGES, "invalidbreedxyz"))
                        .then()
                        .log().all()
                        .extract()
                        .asString();

        assertNotNull(responseBody, "A resposta não deve ser nula.");
        assertFalse(responseBody.isBlank(), "A resposta não deve estar em branco.");
    }
}