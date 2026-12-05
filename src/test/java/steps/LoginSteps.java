package steps;

import io.cucumber.java.en.Given;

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
}
