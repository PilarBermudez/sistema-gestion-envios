

import java.util.ArrayList;
import java.util.List;

public class EnvioFacade {

    private CalculadoraEnvio calculadora;
    private List<String> enviosRegistrados;

    public EnvioFacade() {
        calculadora = new CalculadoraEnvio();
        enviosRegistrados = new ArrayList<>();
    }

    public void registrarEnvio(float peso, EstrategiaEnvio estrategia) {

        // Seleccionar la estrategia
        calculadora.setEstrategia(estrategia);

        // Calcular costo y tiempo
        float costo = calculadora.calcularCosto(peso);
        int tiempo = calculadora.calcularTiempoEntrega();

        // Guardar el envío
        String envio = "Peso: " + peso + " kg"
                + " | Costo: $" + costo
                + " | Tiempo estimado: " + tiempo + " días";

        enviosRegistrados.add(envio);

        System.out.println("Envío registrado correctamente.");
        System.out.println(envio);
    }

    public void mostrarEnvios() {

        System.out.println("\n--- ENVIOS REGISTRADOS ---");

        for (String envio : enviosRegistrados) {
            System.out.println(envio);
        }
    }
}