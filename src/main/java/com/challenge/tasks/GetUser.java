package com.challenge.tasks;

import com.challenge.interactions.api.Get;
import com.challenge.utils.constants.Resources;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.annotations.Step;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class GetUser implements Task {
    private final String userId;

    public GetUser(String userId) {
        this.userId = userId;
    }

    @Override
    @Step("{0} gets user with ID #userId")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Get.to(Resources.USER_BY_ID.getValue().replace("{id}", userId)));
    }

    public static GetUser byId(String userId) {
        return instrumented(GetUser.class, userId);
    }
}