package ec.gob.iess;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
class EjemploTest {
    @Test
    void testHelloEndpoint() {
        given()
          .when().get("/prueba")
          .then()
             .statusCode(200)
             .body(is("Hello from Quarkus REST"));
    }

}