package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import utils.DriverFactory;

public class Hooks {

    @Before
    public void setUp() {
        //  Inicializa el driver antes de cada escenario
        DriverFactory.initDriver();
    }

    @After
    public void tearDown(Scenario scenario) {

        //  Screenshot en caso de fallo
        if (scenario.isFailed()) {
            byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver())
                    .getScreenshotAs(OutputType.BYTES);

            scenario.attach(screenshot, "image/png", "Error Screenshot");
        }

        //  Pequeña pausa opcional (debug visual)
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // ✅ Cerrar navegador correctamente
        DriverFactory.quitDriver();
    }
}