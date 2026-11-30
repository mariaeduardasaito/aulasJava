public class Carro extends Veiculo {
    private double diarias;
    private double valorDiaria;
 
    public Carro(double diarias, double valorDiaria, String nome) {
        super(nome);
        this.diarias = diarias;
        this.valorDiaria = valorDiaria;
    }
 
    public double getDiarias() {
        return diarias;
    }
 
    public void setDiarias(double diarias) {
        this.diarias = diarias;
    }
 
    public double getValorDiaria() {
        return valorDiaria;
    }
 
    public void setValorDiaria(double valorDiaria) {
        this.valorDiaria = valorDiaria;
    }
 
    @Override
    public String toString() {
        return "Carro(" + "diarias=" + diarias
                + ", valorDiaria=" + valorDiaria + ")"
                + super.toString();
    }
 
    @Override
    public double calcularAluguel() {
        return getDiarias() * getValorDiaria();
    }
}