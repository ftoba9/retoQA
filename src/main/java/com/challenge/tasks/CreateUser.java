package com.challenge.tasks;

import static net.serenitybdd.screenplay.Tasks.instrumented;

import com.challenge.interactions.api.Post;
import com.challenge.models.request.UserRequest;
import com.challenge.utils.constants.Resources;

import io.restassured.http.ContentType;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

public class CreateUser implements Task {
    private final UserRequest payload;

    public CreateUser(UserRequest payload) {
        this.payload = payload;
    }

    @Override
    @Step("{0} creates a new user with name #payload.name") // Etiqueta reportes Serenity, {0} es el nombre del actor
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Post.to(Resources.USERS.getValue())
                        .with(request -> request
                                .contentType(ContentType.JSON)
                                .body(payload)));
    }

    /*
     * Recibe los datos del usuario, los entrega a Serenity para que los prepare
     * para generar reportes, retorna la tarea configurada.
     * Luego el actor toma la tarea y la ejecuta.
     */
    public static CreateUser with(UserRequest payload) {
        return instrumented(CreateUser.class, payload); // Metodo Serenity, incializa la clase y habilita reportes QA.
    }
}