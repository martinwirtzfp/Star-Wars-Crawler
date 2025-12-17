package martin.msn.psp;

import com.google.gson.Gson;
import martin.msn.psp.model.Movie;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class PeticionCrawler {
        String baseUrl = "https://swapi.info/api/";
        Gson gson = new Gson();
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

        Movie movie = gson.fromJson(body, Movie.class);

        List<String> personajes = Collections.singletonList(movie.getCharacters().toString());

        for(String personaje : personajes){
            System.out.println(personajes);
        }




    }



}