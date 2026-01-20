package org.example;

import com.google.gson.Gson;

import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Map<String, String> json = Map.of(
                "name", "Danylo",
                "lastName", "Prokhorchuk"
        );

        System.out.println(new Gson().toJson(json));
    }
}