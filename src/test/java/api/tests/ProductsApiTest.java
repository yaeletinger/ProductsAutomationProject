package api.tests;

import api.ApiClient;
import api.ProductsApi;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Fake Store API - products")
class ProductsApiTest {

    private static final String BASE_URL = "https://fakestoreapi.com";

    private final ProductsApi productsApi = new ProductsApi(new ApiClient(BASE_URL));
    private final ObjectMapper json = new ObjectMapper();

    @Test
    @DisplayName("GET /products/1 returns product 1 with all required fields")
    void getSingleProduct() throws IOException, InterruptedException {
        HttpResponse<String> response = productsApi.fetchProduct(1);

        System.out.println("Status Code: " + response.statusCode());
        System.out.println("Response Body: " + response.body());

        assertEquals(200, response.statusCode(), "Status code");
        JsonNode product = json.readTree(response.body());

        assertAll(
                () -> assertEquals(1, product.path("id").asInt(), "id"),
                () -> assertFalse(product.path("title").asText().isBlank(), "title should not be empty"),
                () -> assertTrue(product.path("price").asDouble() > 0, "price should be positive"),
                () -> assertFalse(product.path("category").asText().isBlank(), "category should not be empty"),
                () -> assertTrue(product.path("image").asText().startsWith("https://"), "image should be a URL")
        );
    }

    @Test
    @DisplayName("GET /products?limit=5 returns exactly 5 valid products")
    void getProductsWithLimit() throws IOException, InterruptedException {
        int limit = 5;

        HttpResponse<String> response = productsApi.fetchProducts(limit);

        assertEquals(200, response.statusCode(), "Status code");
        JsonNode products = json.readTree(response.body());

        assertTrue(products.isArray(), "Response should be a JSON array");
        assertEquals(limit, products.size(), "Number of products returned");
        for (JsonNode product : products) {
            assertAll("product " + product.path("id"),
                    () -> assertTrue(product.path("id").asInt() > 0, "id should be positive"),
                    () -> assertFalse(product.path("title").asText().isBlank(), "title should not be empty"),
                    () -> assertTrue(product.path("price").asDouble() > 0, "price should be positive")
            );
        }
    }
}
