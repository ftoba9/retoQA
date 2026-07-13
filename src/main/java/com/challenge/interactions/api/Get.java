package com.challenge.interactions.api;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.rest.abilities.CallAnApi.as;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.rest.interactions.RestInteraction;

public class Get extends RestInteraction {
    private final String resource;

    public Get(String resource) {
        this.resource = resource;
    }

    @Override
    @Step("{0} executes a GET request to #resource")
    public <T extends Actor> void performAs(T actor) {
        rest().log().all().get(as(actor).resolve(this.resource)).then().log().all();
    }

    public static Get to(String resource) {
        return instrumented(Get.class, resource);
    }
}