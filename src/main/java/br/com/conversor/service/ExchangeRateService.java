package br.com.conversor.service;

import br.com.conversor.exception.ApiException;
import br.com.conversor.model.ExchangeResponse;
import br.com.conversor.util.ApiConfig;
import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ExchangeRateService {

    private final HttpClient client;
    private final Gson gson;

    public ExchangeRateService() {
        this.client = HttpClient.newHttpClient();
        this.gson = new Gson();
    }

    public double convert(double value, String from, String to) {
        double rate = getRate(from, to);
        return value * rate;
    }

    private double getRate(String from, String to) {
        try{
            String url = ApiConfig.BASE_URL + ApiConfig.API_KEY + "/latest/" + from;

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 404) {
                throw new ApiException("Moeda de origem inválida.");
            }

            if (response.statusCode() != 200) {
                throw new ApiException("Erro na API. Status: " + response.statusCode());
            }

            ExchangeResponse data =
                    gson.fromJson(response.body(), ExchangeResponse.class);

            Double rate = data.getConversionRates().get(to);

            if (rate == null) {
                throw new ApiException("Moeda destino Inválida.");
            }

         return  rate;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
