package br.projeto.ExchangeService;

import br.projeto.ConvertResponse.ConvertResponse;
import com.google.gson.Gson;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ExchangeService {

    private static String API_KEY = "1e430c6c0dc33e9d3e869433";
    private static String URL_BASE = "https://v6.exchangerate-api.com/v6/";

    private HttpClient client = HttpClient.newHttpClient();
    private Gson gson = new Gson();

    public ConvertResponse pair(String from, String to, double amount)
            throws IOException, InterruptedException {

        String url = URL_BASE + API_KEY + "/pair/" + from + "/" + to + "/" + amount;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Accept", "application/json")
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("Erro HTTP: " + response.statusCode());
        }

        return gson.fromJson(response.body(), ConvertResponse.class);
    }
}
