package com.challenge.utils.config;

import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.thucydides.model.util.EnvironmentVariables;

public class EnvironmentConfig {

    private final EnvironmentVariables environmentVariables;

    // Constructor que recibe las variables de entorno inyectadas por Serenity
    public EnvironmentConfig(EnvironmentVariables environmentVariables) {
        this.environmentVariables = environmentVariables;
    }

    // Obtiene la URL base configurada para el ambiente activo en serenity.conf
    // @return String con la URL base (ej. https://reqres.in/api)
    public String getBaseUrl() {
        return EnvironmentSpecificConfiguration.from(environmentVariables)
                .getProperty("webdriver.base.url");
    }

    // Método de utilidad para recuperar cualquier otra propiedad personalizada
    // @String path Ruta de la propiedad (ej. "restapi.timeout")
    public String getProperty(String path) {
        return EnvironmentSpecificConfiguration.from(environmentVariables)
                .getProperty(path);
    }
}
