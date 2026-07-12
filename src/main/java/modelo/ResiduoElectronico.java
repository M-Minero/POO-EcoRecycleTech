package modelo;

public class ResiduoElectronico extends Residuo {
    public ResiduoElectronico(String id, double peso) { super(id, peso, true); }
    @Override public String getTipo() { return "Residuo Electronico"; }
    @Override public boolean esReciclable() { return peso > 0.5; }
}