package com.challenge.tasks;

import com.challenge.interactions.api.Delete;
import com.challenge.utils.constants.Resources;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.annotations.Step;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class DeleteUser implements Task {
    private final String userId;

    public DeleteUser(String userId) {
        this.userId = userId;
    }

    @Override
    @Step("{0} deletes user with ID #userId")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Delete.to(Resources.USER_BY_ID.getValue().replace("{id}", userId)));
    }

    public static DeleteUser byId(String userId) {
        return instrumented(DeleteUser.class, userId);
    }
}