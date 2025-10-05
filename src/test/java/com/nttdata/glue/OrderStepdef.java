package com.nttdata.glue;

import com.nttdata.steps.OrderStep;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import net.thucydides.core.annotations.Steps;
import java.util.Map;

public class OrderStepdef {

    @Steps
    OrderStep orderStep;

    private long idOrden;

    @Given("que quiero crear una orden con los siguientes datos")
    public void queQuieroCrearUnaOrdenConLosSiguientesDatos(io.cucumber.datatable.DataTable dataTable) {
        Map<String, String> datos = dataTable.asMap(String.class, String.class);
        idOrden = Long.parseLong(datos.get("id"));
        orderStep.crearOrden(idOrden, datos);
    }

    @When("consulto la orden creada")
    public void consultoLaOrdenCreada() {
        orderStep.consultarOrdenPorId(idOrden);
    }

    @Then("el código de respuesta es {int}")
    public void elCodigoDeRespuestaEs(int code) {
        orderStep.validarCodigoRespuesta(code);
    }

    @And("el campo {string} no es nulo")
    public void elCampoNoEsNulo(String campo) {
        orderStep.validarCampoNoNulo(campo);
    }

    @And("el campo {string} es {string}")
    public void elCampoEsString(String campo, String valor) {
        orderStep.validarCampoString(campo, valor);
    }
}
