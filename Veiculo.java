public abstract class Veiculo {
    private String nome;
 
    public Veiculo(String nome) {
        this.nome = nome;
    }
 
    public String getNome() {
        return nome;
    }
 
    public void setNome(String nome) {
        this.nome = nome;
    }
 
    @Override
    public String toString() {
        return "Veiculo(" + "nome=" + nome + ')';
    }
 
    public abstract double calcularAluguel();
}
