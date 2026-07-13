package com.challenge.utils.constants;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum Resources {
    USERS("/users"),
    USER_BY_ID("/users/{id}");

    private final String value; // Almacena la ruta de la API
}
