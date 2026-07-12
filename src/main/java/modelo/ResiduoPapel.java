package modelo;

public class ResiduoPapel extends Residuo {
    public ResiduoPapel(String id, double peso) { super(id, peso, false); }
    @Override public String getTipo() { return "Papel/Carton"; }
    @Override public boolean esReciclable() { return !esToxico; }
}