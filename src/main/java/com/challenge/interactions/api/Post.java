package com.challenge.interactions.api;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.rest.abilities.CallAnApi.as;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.rest.interactions.RestInteraction;

public class Post extends RestInteraction {
    private final String resource;

    public Post(String resource) {
        this.resource = resource;
    }

    @Override
    @Step("{0} executes a POST request to #resource")
    public <T extends Actor> void performAs(T actor) {
        rest().relaxedHTTPSValidation().log().all().post(as(actor).resolve(this.resource)).then().log().all();
    }

    public static Post to(String resource) {
        return instrumented(Post.class, resource);
    }
}
/*
 * Crear un usuario (Método POST)
 * Envía datos (nombre y profesión).
 * URL: https://reqres.in/api/users
 * Resultado: Código 201 Created con los datos del usuario y un ID asignado.
 */