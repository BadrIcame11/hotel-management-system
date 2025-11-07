package com.nobu.hotel.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ChatRequest {
    @NotBlank
    @Size(min = 1, max = 2000)
    private String message;

    private String lang = "fr"; // default language

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getLang() { return lang; }
    public void setLang(String lang) { this.lang = lang; }
}


