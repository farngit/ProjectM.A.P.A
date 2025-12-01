package Francesco;

public class Main {
    public static void main(String[] args) {

        // Criando um array de Veiculos (polimorfismo)
        Veiculo[] veiculos = new Veiculo[4];

        // Instâncias criadas para teste
        veiculos[0] = new Veiculo("ABC-1234", 2010);
        veiculos[1] = new Caminhao("KTR-8899", 2015, 4);
        veiculos[2] = new Onibus("BUS-2020", 2020, 52);
        veiculos[3] = new Caminhao("RTE-4455", 2018, 6);

        // Exibindo os dados no console
        System.out.println("===== Veículos no Sistema =====");
        for (Veiculo v : veiculos) {
            v.exibirDados();  // polimorfismo
        }
    }
}
