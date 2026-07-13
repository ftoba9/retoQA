package com.challenge.runners;

import com.challenge.models.request.UserRequest;
import com.challenge.questions.TheResponseBody;
import com.challenge.questions.TheStatusCode;
import com.challenge.tasks.CreateUser;
import com.challenge.tasks.DeleteUser;
import com.challenge.tasks.GetUser;
import com.challenge.tasks.UpdateUser;
import com.challenge.utils.config.EnvironmentConfig;
import net.datafaker.Faker;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import net.thucydides.model.util.EnvironmentVariables;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

@ExtendWith(SerenityJUnit5Extension.class)
class UserCrudTest {

        private final Actor actor = Actor.named("Tyba Automation Actor");
        private final Faker faker = new Faker();

        // Serenity inyecta automáticamente esta variable desde el entorno de ejecución
        private EnvironmentVariables environmentVariables;
        private EnvironmentConfig environmentConfig;

        @BeforeEach
        void setUp() {
                // Ignorar la validación SSL, aplica a todos los métodos
                io.restassured.RestAssured.useRelaxedHTTPSValidation();

                // Inicializamos nuestro EnvironmentConfig pasando las variables inyectadas
                environmentConfig = new EnvironmentConfig(environmentVariables);

                // Consumimos la URL de forma limpia y transparente
                String baseUrl = environmentConfig.getBaseUrl();

                // Limpiar filtros header
                net.serenitybdd.rest.SerenityRest.replaceFiltersWith(java.util.Collections.emptyList());

                // Asignar header
                net.serenitybdd.rest.SerenityRest.filters(new io.restassured.filter.Filter() {
                        @Override
                        public io.restassured.response.Response filter(
                                        io.restassured.specification.FilterableRequestSpecification requestSpec,
                                        io.restassured.specification.FilterableResponseSpecification responseSpec,
                                        io.restassured.filter.FilterContext ctx) {
                                requestSpec.header("x-api-key", "free_user_3GQZjNRBfiEo6LklOmXhiHbqAb7");
                                return ctx.next(requestSpec, responseSpec);
                        }
                });

                // El actor adquiere la habilidad de llamar a la API con la URL base
                actor.can(CallAnApi.at(baseUrl));
        }

        @Test
        void shouldCreateUserSuccessfully() {
                // Creación data
                UserRequest newUser = UserRequest.builder()
                                .name(faker.name().fullName())
                                .job(faker.job().title())
                                .build();

                // Actor ejecuta la tarea mediante perfomAs de CreateUser
                actor.attemptsTo(CreateUser.with(newUser));

                // Verificación del resultado (pregunta, comparador)
                actor.should(
                                seeThat("El código de estado es 201", TheStatusCode.was(), equalTo(201)),
                                seeThat("El nombre del usuario es el mismo que se envio", TheResponseBody.receivedWas()
                                                .path("name"), equalTo(newUser.getName())));
        }

        @Test
        void shouldReadUserSuccessfully() {
                // Actor ejecuta la tarea mediante perfomAs de GetUser
                actor.attemptsTo(GetUser.byId("2"));

                // Verificación del resultado (pregunta, comparador)
                actor.should(seeThat("El código de estado es 200", TheStatusCode.was(), equalTo(200)));
        }

        @Test
        void shouldUpdateUserSuccessfully() {
                // Creación data
                UserRequest updatedUser = UserRequest.builder()
                                .name(faker.name().fullName())
                                .job(faker.job().title())
                                .build();

                // Actor ejecuta la tarea mediante perfomAs de UpdateUser
                actor.attemptsTo(UpdateUser.forUser("2", updatedUser));

                // Verificación del resultado (pregunta, comparador)
                actor.should(seeThat("El código de estado es 200", TheStatusCode.was(), equalTo(200)),
                                seeThat("El nombre se actualizó correctamente", TheResponseBody.receivedWas()
                                                .path("name"), equalTo(updatedUser.getName())),
                                seeThat("El puesto de trabajo se actualizó correctamente", TheResponseBody.receivedWas()
                                                .path("job"), equalTo(updatedUser.getJob())));
        }

        @Test
        void shouldDeleteUserSuccessfully() {
                // Actor ejecuta la tarea mediante perfomAs de DeleteUser
                actor.attemptsTo(DeleteUser.byId("10"));

                // Verificación del resultado (pregunta, comparador)
                actor.should(seeThat("El código de estado es 204", TheStatusCode.was(), equalTo(204)));
        }
}