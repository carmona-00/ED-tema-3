package es.iesguzmanes.app;

import es.iesguzmanes.utiles.Calculadora;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        int resultado = Calculadora.sumar(2, 3);
        logger.info("Resultado de Calculadora.sumar(2, 3): {}", resultado);
        logger.error("Error provocado para comprobar el registro en consola y en logs/app.log");
    }
}