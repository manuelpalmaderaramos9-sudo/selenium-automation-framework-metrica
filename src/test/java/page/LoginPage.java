package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    //  Selectores
    private By email = By.name("email");
    private By password = By.name("password");
    private By loginButton = By.xpath("//button[text()='Login']");

    //  CAMBIO IMPORTANTE (selector correcto)
    private By logoutButton = By.xpath("//a[contains(text(),'Logout')]");
    private By errorMessage = By.xpath("//p[contains(text(),'incorrect')]");

    //  Abrir página
    public void open(String url) {
        driver.get(url);
    }

    //  Login con waits
    public void login(String user, String pass) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(email)).clear();
        wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys(user);

        wait.until(ExpectedConditions.visibilityOfElementLocated(password)).clear();
        wait.until(ExpectedConditions.visibilityOfElementLocated(password)).sendKeys(pass);

        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    // Validación login exitoso
    public boolean isLoginSuccess() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(logoutButton)
        ).isDisplayed();
    }

    //  Validación login inválido
    public boolean isErrorVisible() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(errorMessage)
        ).isDisplayed();
    }
}