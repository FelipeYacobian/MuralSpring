package br.com.felipeyacobian.mural.dto;

public record ListedMessage(
        String from,
        String to,
        String message,
        String timestamp
) {}