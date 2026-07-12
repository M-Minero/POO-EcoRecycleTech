import modelo.PlantaReciclaje;
import vista.VentanaPlanta;
import controlador.PlantaController;

public class Main {
    public static void main(String[] args) {
        // Lanzamiento respetando el hilo de eventos de Swing (EDT)
        javax.swing.SwingUtilities.invokeLater(() -> {
            PlantaReciclaje modelo = new PlantaReciclaje();
            VentanaPlanta vista = new VentanaPlanta();
            new PlantaController(modelo, vista);
            vista.setVisible(true);
        });
    }
}