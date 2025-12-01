package Francesco;

// subclasse Ônibus herdando de Veiculo
public class Onibus extends Veiculo {

    private int assentos;

    // Construtor de exibição
    public Onibus(String placa, int ano, int assentos) {
        super(placa, ano);
        this.assentos = assentos;
    }

    // Setter dos assentos
    public void setAssentos(int assentos) {
        this.assentos = assentos;
    }

    // Getter dos assentos
    public int getAssentos() {
        return assentos;
    }

    // método sobrescrito para exibição dos dados
    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Assentos: " + assentos);
        System.out.println("-----------------------------");
    }
}
