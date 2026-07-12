package modelo;

public class ResiduoVidrio extends Residuo {
    public ResiduoVidrio(String id, double peso) { super(id, peso, false); }
    @Override public String getTipo() { return "Botella Vidrio"; }
    @Override public boolean esReciclable() { return true; }
}