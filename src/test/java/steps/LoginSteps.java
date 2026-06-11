package steps;

import io.cucumber.java.es.*;
import org.testng.Assert;

import page.LoginPage;
import utils.DriverFactory;
import utils.JsonReader;

public class LoginSteps {

    private LoginPage loginPage;

    @Dado("el usuario abre la pagina de login")
    public void abrirLogin() {
        loginPage = new LoginPage(DriverFactory.getDriver());
        loginPage.open("https://www.automationexercise.com/login");
    }

    @Cuando("ingresa usuario valido")
    public void ingresa_usuario_valido() {
        String email = JsonReader.get("validUser.email");
        String password = JsonReader.get("validUser.password");
        loginPage.login(email, password);
    }

    @Cuando("ingresa usuario invalido")
    public void ingresa_usuario_invalido() {
        String email = JsonReader.get("invalidUser.email");
        String password = JsonReader.get("invalidUser.password");
        loginPage.login(email, password);
    }

    @Entonces("el login debe ser exitoso")
    public void validarLoginExitoso() {
        Assert.assertTrue(loginPage.isLoginSuccess());
    }

    @Entonces("debe mostrar mensaje de error")
    public void validarLoginInvalido() {
        Assert.assertTrue(loginPage.isErrorVisible());
    }
}
