package org.nicolas;

import java.io.IOError;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class GitHubClient {
    private static final String BASE_URL = "https://api.github.com/users/";

    public String fetchEventsJson(String username) throws IOException, InterruptedException {
        // 1. Monta a URL completa
        String url = BASE_URL + username + "/events";

        // 2. Cria o cliente HTTP
        HttpClient client = HttpClient.newHttpClient();

        // 3. Monta a requisição
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Accept", "application/vnd.github.v3+json")
                .header("User-Agent", "Java-CLI-App") // GitHub exige um isso
                .build();

        // 4. Envia a requisição e obtém a resposta
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        // 5. Verifica o status da resposta
        if (response.statusCode() != 200) {
            throw new RuntimeException("Erro ao buscar eventos: " + response.statusCode());
        }

        // 6. Retorna o corpo da resposta (JSON)
        return response.body();
    }
}
