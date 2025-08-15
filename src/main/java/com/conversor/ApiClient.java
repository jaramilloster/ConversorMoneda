package com.conversor;

import com.google.gson.Gson;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiClient {
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/";
    // Reemplaza "YOUR_API_KEY" en el código o exporta la variable de entorno EXCHANGERATE_API_KEY
    private static final String API_KEY = "YOUR_API_KEY";

    private final HttpClient client = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    private String apiKey() {
        String env = System.getenv("EXCHANGERATE_API_KEY");
        if (env != null && !env.isBlank()) return env;
        return API_KEY;
    }

    public TasasDeCambio obtenerTasas(String monedaBase) throws IOException, InterruptedException {
        String url = BASE_URL + apiKey() + "/latest/" + monedaBase;
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("Error HTTP " + response.statusCode() + ": " + response.body());
        }
        return gson.fromJson(response.body(), TasasDeCambio.class);
    }

    public double obtenerTasa(String desde, String hacia) throws IOException, InterruptedException {
        TasasDeCambio tasas = obtenerTasas(desde);
        if (tasas == null || tasas.getConversion_rates() == null) {
            throw new IOException("Respuesta inválida de la API");
        }
        Double rate = tasas.getConversion_rates().get(hacia);
        if (rate == null) {
            throw new IOException("La moneda " + hacia + " no está disponible");
        }
        return rate;
    }
}
