package br.com.localizacep.cliente;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class ClienteViaCep {
    private static final String URL_BASE = "https://viacep.com.br/ws/";

    private final HttpClient httpClient;

    public ClienteViaCep() {
        this.httpClient = HttpClient.newHttpClient();
    }

    public String buscarEnderecoJson(String cep) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(URL_BASE + cep + "/json/"))
                .timeout(Duration.ofSeconds(10))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("status HTTP " + response.statusCode());
        }

        return response.body();
    }
}
