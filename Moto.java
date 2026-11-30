public class Moto extends Veiculo {
    private double quilometros;
    private double valorKm;
 
    public Moto(double quilometros, double valorKm, String nome) {
        super(nome);
        this.quilometros = quilometros;
        this.valorKm = valorKm;
    }
 
    public double getQuilometros() {
        return quilometros;
    }
 
    public void setQuilometros(double quilometros) {
        this.quilometros = quilometros;
    }
 
    public double getValorKm() {
        return valorKm;
    }
 
    public void setValorKm(double valorKm) {
        this.valorKm = valorKm;
    }
 
    @Override
    public String toString() {
        return "Moto(" + "quilometros=" + quilometros
                + ", valorKm=" + valorKm + ")"
                + super.toString();
    }
 
    @Override
    public double calcularAluguel() {
        return getQuilometros() * getValorKm();
    }
}