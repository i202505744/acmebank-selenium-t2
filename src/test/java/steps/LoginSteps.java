package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.junit.jupiter.api.Assertions;

public class LoginSteps {

    private final GlobalSteps global;

    public LoginSteps(GlobalSteps global) {
        this.global = global;
    }

    @Given("Se navega a la pagina de Login")
    public void navegarPagina() {
        global.driver.get(
                getClass().getClassLoader()
                        .getResource("login_acmebank.html").toExternalForm()
        );
    }

    @When("Se completa el formulario con el username {string} y el password {string}")
    public void completarFormulario(String username, String password) {
        global.driver.findElement(By.id("username")).sendKeys(username);
        global.driver.findElement(By.id("password")).sendKeys(password);
        global.driver.findElement(By.id("loginBtn")).click();
    }

    @Then("Se verifica que el mensaje es {string}")
    public void verificarMensaje(String mensajeEsperado) {
        final var mensaje = global.driver.findElement(By.id("mensaje"));
        Assertions.assertEquals(mensajeEsperado, mensaje.getText());
    }
}
