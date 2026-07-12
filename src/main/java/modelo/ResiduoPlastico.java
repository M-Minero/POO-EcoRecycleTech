package modelo;

public class ResiduoPlastico extends Residuo {
    public ResiduoPlastico(String id, double peso) { super(id, peso, false); }
    @Override public String getTipo() { return "PET Plastico"; }
    @Override public boolean esReciclable() { return peso > 0.01; }
}