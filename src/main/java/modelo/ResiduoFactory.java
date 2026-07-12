package modelo;

import java.util.Random;
import java.util.UUID;

public class ResiduoFactory {
    private static final Random rand = new Random();

    public static Residuo generarResiduoAleatorio() {
        String id = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        double peso = 0.1 + (10.0 - 0.1) * rand.nextDouble(); // Peso entre 0.1 y 10kg
        int tipo = rand.nextInt(4); // 0 a 3 (incluye el nuevo tipo electrónico)

        switch (tipo) {
            case 0: return new ResiduoPlastico(id, peso);
            case 1: return new ResiduoVidrio(id, peso);
            case 2: return new ResiduoPapel(id, peso);
            case 3: return new ResiduoElectronico(id, peso);
            default: return new ResiduoPlastico(id, peso);
        }
    }
}