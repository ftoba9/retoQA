package com.challenge.interactions.api;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.rest.abilities.CallAnApi.as;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.rest.interactions.RestInteraction;

public class Put extends RestInteraction {
    private final String resource;

    public Put(String resource) {
        this.resource = resource;
    }

    @Override
    @Step("{0} executes a PUT request to #resource")
    public <T extends Actor> void performAs(T actor) {
        rest().log().all().put(as(actor).resolve(this.resource)).then().log().all();
    }

    public static Put to(String resource) {
        return instrumented(Put.class, resource);
    }
}