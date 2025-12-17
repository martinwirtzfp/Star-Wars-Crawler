package martin.msn.psp;

import com.google.gson.Gson;
import martin.msn.psp.model.Movie;
import martin.msn.psp.model.Planets;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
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

        HttpResponse<String> response = future.join();
        String body = response.body();

        Movie movie = gson.fromJson(body, Movie.class);
        System.out.println(movie);
        List<String> planets = movie.getPlanets();

        for (String planet: planets){
            HttpClient clientPlanets= HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(planet))
                    .GET()
                    .build();
            CompletableFuture<HttpResponse<String>> futurePlanet =
                    clientPlanets.sendAsync(request, HttpResponse.BodyHandlers.ofString());
            HttpResponse<String> responsePlanet = futurePlanet.join();
            String bodyPlanet = responsePlanet.body();
            Planets planetGson = gson.fromJson(bodyPlanet, Planets.class);
            System.out.println(planetGson);
        }
    }




    }



