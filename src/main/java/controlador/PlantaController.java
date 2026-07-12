package controlador;

import modelo.PlantaReciclaje;
import modelo.Contenedor;
import modelo.Residuo;
import vista.VentanaPlanta;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class PlantaController {
    private PlantaReciclaje modelo;
    private VentanaPlanta vista;

    public PlantaController(PlantaReciclaje modelo, VentanaPlanta vista) {
        this.modelo = modelo;
        this.vista = vista;

        this.modelo.cargarEstado();
        actualizarPantalla();

        this.vista.addSimularListener(e -> {
            modelo.simularEntrada();
            actualizarPantalla();
        });

        this.vista.addProcesarListener(e -> {
            try {
                String resultado = modelo.procesarSiguiente();
                actualizarPantalla();
                if(resultado.contains("Procesado")) {
                    System.out.println(resultado);
                }
            } catch (Exception ex) {
                vista.mostrarAlerta(ex.getMessage());
            }
        });

        this.vista.addVaciarListener(e -> {
            for (Contenedor c : modelo.getContenedores()) {
                c.vaciar();
            }
            actualizarPantalla();
        });

        this.vista.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                modelo.guardarEstado();
            }
        });
    }

    private void actualizarPantalla() {
        StringBuilder sbCinta = new StringBuilder();
        for (Residuo r : modelo.getCintaTransportadora()) {
            sbCinta.append(r.getID()).append(" - ").append(r.getTipo())
                   .append(" (").append(String.format("%.2f", r.getPeso())).append(" kg)\n");
        }
        vista.actualizarCinta(sbCinta.toString());

        StringBuilder sbCont = new StringBuilder();
        for (Contenedor c : modelo.getContenedores()) {
            sbCont.append(c.getNombre()).append(":\n  ")
                  .append(String.format("%.2f", c.getLlenadoActual())).append(" / ")
                  .append(c.getCapacidadMaxima()).append(" kg (")
                  .append(String.format("%.1f", c.getPorcentajeLlenado())).append("%)\n\n");
        }
        vista.actualizarContenedores(sbCont.toString());
    }
}