package com.challenge.questions;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class TheResponseBody implements Question<Object> {

    private String jsonPath;

    @Override
    public Object answeredBy(Actor actor) {
        if (jsonPath != null) {
            return SerenityRest.lastResponse().path(jsonPath);
        }
        return SerenityRest.lastResponse().asString();
    }

    public static TheResponseBody receivedWas() {
        return new TheResponseBody();
    }

    public TheResponseBody path(String jsonPath) {
        this.jsonPath = jsonPath;
        return this;
    }
}
