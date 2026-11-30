public class Locadora {
 
    public static void main(String[] args) {
 
        Carro carro = new Carro(5, 150.0, "Fiat Uno");
 
        Moto moto = new Moto(100, 2.0, "Honda CG");
 
        System.out.println("Veiculos processados individualmente:");
 
        System.out.printf("%s, aluguel: R$ %.2f%n",
                carro, carro.calcularAluguel());
 
        System.out.printf("%s, aluguel: R$ %.2f%n",
                moto, moto.calcularAluguel());
 
        Veiculo veiculos[] = new Veiculo[2];
 
        veiculos[0] = carro;
        veiculos[1] = moto;
 
        System.out.println("\nVeiculos processados utilizando POLIMORFISMO:");
 
        for (Veiculo veiculoCorrente : veiculos) {
 
            System.out.println(veiculoCorrente);
 
            System.out.printf("Aluguel: R$ %.2f%n",
                    veiculoCorrente.calcularAluguel());
        }
    }
}