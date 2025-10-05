package com.nttdata.steps;

import net.serenitybdd.rest.SerenityRest;
import io.restassured.http.ContentType;
import java.util.Map;

public class OrderStep {

    private String endpointBase = "https://petstore.swagger.io/v2";


    public void crearOrden(long id, Map<String, String> datos) {
        String body = "{"
                + "\"id\":" + id + ","
                + "\"petId\":" + datos.get("petId") + ","
                + "\"quantity\":" + datos.get("quantity") + ","
                + "\"shipDate\":\"2025-10-05T00:00:00.000Z\","
                + "\"status\":\"" + datos.get("status") + "\","
                + "\"complete\":true"
                + "}";

        SerenityRest
                .given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post(endpointBase + "/store/order")
                .then()
                .statusCode(200);
    }

    public void consultarOrdenPorId(long id) {
        SerenityRest
                .given()
                .pathParam("orderId", id)
                .when()
                .get(endpointBase + "/store/order/{orderId}");
    }

    public void validarCodigoRespuesta(int code) {
        SerenityRest.restAssuredThat(response -> response.statusCode(code));
    }

    public void validarCampoNoNulo(String campo) {
        SerenityRest.restAssuredThat(response -> response.body(campo, org.hamcrest.Matchers.notNullValue()));
    }

    public void validarCampoString(String campo, String valor) {
        SerenityRest.restAssuredThat(response -> response.body(campo, org.hamcrest.Matchers.equalTo(valor)));
    }
}
