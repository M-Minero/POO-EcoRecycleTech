package modelo;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class PlantaReciclaje {
    private List<Contenedor> contenedores;
    private List<Residuo> cintaTransportadora;

    public PlantaReciclaje() {
        contenedores = new ArrayList<>();
        contenedores.add(new Contenedor("PET Plastico", 50.0));
        contenedores.add(new Contenedor("Botella Vidrio", 100.0));
        contenedores.add(new Contenedor("Papel/Carton", 40.0));
        contenedores.add(new Contenedor("Residuo Electronico", 30.0));
        
        cintaTransportadora = new ArrayList<>();
    }

    public List<Contenedor> getContenedores() { return contenedores; }
    public List<Residuo> getCintaTransportadora() { return cintaTransportadora; }

    public void simularEntrada() {
        cintaTransportadora.add(ResiduoFactory.generarResiduoAleatorio());
    }

    public String procesarSiguiente() throws Exception {
        if (cintaTransportadora.isEmpty()) return "Cinta vacía.";

        Residuo r = cintaTransportadora.get(0);
        Contenedor destino = buscarContenedorPara(r.getTipo());

        if (destino == null) {
            cintaTransportadora.remove(0);
            return "Error: No hay contenedor para " + r.getTipo();
        }

        if (destino.agregarResiduo(r.getPeso())) {
            cintaTransportadora.remove(0);
            registrarLog(r);
            return "Procesado: " + r.getTipo() + " (" + String.format("%.2f", r.getPeso()) + " kg)";
        } else {
            throw new Exception("¡ALERTA! El contenedor de " + destino.getNombre() + " está LLENO.");
        }
    }

    private Contenedor buscarContenedorPara(String tipo) {
        for (Contenedor c : contenedores) {
            if (c.getNombre().equalsIgnoreCase(tipo)) return c;
        }
        return null;
    }

    private void registrarLog(Residuo r) {
        try (FileWriter fw = new FileWriter("recycle.log", true);
             PrintWriter pw = new PrintWriter(fw)) {
            String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            pw.println(fecha + " | ID: " + r.getID() + " | Tipo: " + r.getTipo() + " | Peso: " + String.format("%.2f", r.getPeso()) + "kg");
        } catch (IOException e) {
            System.err.println("Error al escribir log: " + e.getMessage());
        }
    }

    public void guardarEstado() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("estado_planta.json"))) {
            writer.println("{");
            for (int i = 0; i < contenedores.size(); i++) {
                Contenedor c = contenedores.get(i);
                writer.print("  \"" + c.getNombre() + "\": " + String.format(Locale.US, "%.2f", c.getLlenadoActual()));
                if (i < contenedores.size() - 1) writer.println(",");
                else writer.println();
            }
            writer.println("}");
        } catch (IOException e) {
            System.err.println("Error al guardar estado: " + e.getMessage());
        }
    }

    public void cargarEstado() {
        File file = new File("estado_planta.json");
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.contains(":") && !line.trim().equals("{") && !line.trim().equals("}")) {
                    String[] parts = line.split(":");
                    String nombre = parts[0].replace("\"", "").trim();
                    double valor = Double.parseDouble(parts[1].replace(",", "").trim());
                    
                    Contenedor c = buscarContenedorPara(nombre);
                    if (c != null) c.setLlenadoActual(valor);
                }
            }
        } catch (Exception e) {
            System.err.println("Error al cargar estado: " + e.getMessage());
        }
    }
}