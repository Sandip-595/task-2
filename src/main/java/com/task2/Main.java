package com.task2;

// Required classes for making HTTP requests
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

// Gson classes for parsing JSON data
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class Main {

    public static void main(String[] args) {

        // API URL that provides latest currency exchange rates with USD as base
        String url = "https://cdn.jsdelivr.net/npm/@fawazahmed0/currency-api@latest/v1/currencies/usd.json";

        // Create an HttpClient instance to send HTTP requests
        HttpClient client = HttpClient.newHttpClient();

        // Build an HTTP GET request using the provided URL
        HttpRequest request = HttpRequest
                                .newBuilder()
                                .uri(URI.create(url))
                                .build();

        try {
            // Send the request and receive the response as a String
            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            // Extract the JSON response body
            String jsonResponse = response.body();

            // Parse the JSON string into a JsonObject
            JsonObject jsonObject =
                    JsonParser.parseString(jsonResponse).getAsJsonObject();

            // Extract the "usd" object containing all currency rates
            JsonObject currency = jsonObject.getAsJsonObject("usd");

            // Iterate through all currency codes and print their exchange rates
            for (String key : currency.keySet()) {
                Object value = currency.get(key);
                System.out.println(key + " - " + value);
            }

        } catch (Exception e) {
            // Handle any exceptions such as network or parsing errors
            System.out.println(e.getMessage());
        }
    }
}
