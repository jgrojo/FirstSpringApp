package com.jrg.service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class GsonService {
    Gson gson;

    public GsonService() {
        gson = new GsonBuilder().setPrettyPrinting().create();
    }

    public String returnJson(String content) {
        return content.isBlank() ? gson.toJson("Hello World!") : gson.toJson(content);
    }

}
