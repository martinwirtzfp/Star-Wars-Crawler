package martin.msn.psp;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

public class PeticionPrueba {
        String baseUrl = "https://swapi.dev/api/";
    public void queryMovie(int idMovie){
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "films/" + idMovie))
                .GET()
                .build();

        CompletableFuture<HttpResponse<String>> future =
                client.sendAsync(req, HttpResponse.BodyHandlers.ofString());

        System.out.println("Petición enviada. El programa no se bloquea.");

        HttpResponse<String> response = future.join();
        String body = response.body();

        System.out.println("Body de la respuesta: ");
        System.out.println(body);
    }



}