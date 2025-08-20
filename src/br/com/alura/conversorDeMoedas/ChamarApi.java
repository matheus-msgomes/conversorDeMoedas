package br.com.alura.conversorDeMoedas;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ChamarApi {
    private String moeda;
    private String texto;


    public String chamada(Moeda moeda) throws IOException, InterruptedException {

        String v6Api = "https://v6.exchangerate-api.com/v6/e7887b5c85bd0be5171d5a44/latest/" + moeda.getSimbolo(); //API presente no gmail

        HttpClient client = HttpClient.newHttpClient(); //Buscar saber o que cada um significa!!
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(v6Api))
                .build(); //Até aqui é somente a requisição
        HttpResponse<String> response = client //response é a resposta
                .send(request, HttpResponse.BodyHandlers.ofString());

        texto = response.body();

        return texto;
        
        
    }

    @Override
    public String toString() {
        return "olha a json aqui seu sem vergonha:" +
                  texto;
    }
}

