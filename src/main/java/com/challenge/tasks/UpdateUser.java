package com.challenge.tasks;

import com.challenge.interactions.api.Put;
import com.challenge.models.request.UserRequest;
import com.challenge.utils.constants.Resources;
import io.restassured.http.ContentType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.annotations.Step;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class UpdateUser implements Task {
    private final String userId;
    private final UserRequest payload;

    public UpdateUser(String userId, UserRequest payload) {
        this.userId = userId;
        this.payload = payload;
    }

    @Override
    @Step("{0} updates user with ID #userId with name #payload.name")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Put.to(Resources.USER_BY_ID.getValue().replace("{id}", userId))
                        .with(request -> request
                                .contentType(ContentType.JSON)
                                .body(payload)));
    }

    public static UpdateUser forUser(String userId, UserRequest payload) {
        return instrumented(UpdateUser.class, userId, payload);
    }
}