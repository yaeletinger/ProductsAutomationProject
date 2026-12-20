package api;

import java.io.IOException;
import java.net.http.HttpResponse;

/** Endpoints of https://fakestoreapi.com/products */
public class ProductsApi {

    private final ApiClient client;

    public ProductsApi(ApiClient client) {
        this.client = client;
    }

    public HttpResponse<String> fetchProducts(int limit) throws IOException, InterruptedException {
        return client.get("/products?limit=" + limit);
    }

    public HttpResponse<String> fetchProduct(int id) throws IOException, InterruptedException {
        return client.get("/products/" + id);
    }
}
