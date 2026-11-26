package org.example.Utils;

import io.cucumber.java.*;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import static net.thucydides.core.webdriver.ThucydidesWebDriverSupport.getDriver;

public class PreAndProsCondition {
    private static final Logger LOGGER = LoggerFactory.getLogger(PreAndProsCondition.class);
    public static String screenShot = Parameters.RutaEvidencia;

    @Before
    public void beforeScenario(Scenario scenario) {
        OnStage.setTheStage(new OnlineCast());
        String safe = scenario.getName().replaceAll("[^a-zA-Z0-9_-]", "_");
        screenShot = Parameters.RutaEvidencia + ScreenShot.getCurrentDateTime() + "_" + safe + "_" + java.util.UUID.randomUUID().toString().substring(0,8);
        Parameters.RutaEvidenciaActual = screenShot;
        ScreenShot.createFolder(screenShot);
        LOGGER.info("Inicia: {}", scenario.getName());
    }
    @After
    public void afterScenario(Scenario scenario) {
        try {
            ScreenShot.captureScreenshot(getDriver(), screenShot, scenario.isFailed() ? "FALLO" : "RESULTADO");
        } catch (RuntimeException ex) {
            LOGGER.warn("No se pudo guardar la captura final: {}", ex.toString());
        } finally {
            LOGGER.info("Finaliza: {} - {}", scenario.getName(), scenario.getStatus());
            OnStage.drawTheCurtain();
            screenShot = Parameters.RutaEvidencia;
        }
    }
}
