package Francesco;

// subclasse Caminhão herdando de Veiculo
public class Caminhao extends Veiculo {

    private int eixos;

    // construtor da exibição
    public Caminhao(String placa, int ano, int eixos) {
        super(placa, ano);
        this.eixos = eixos;
    }

    // setter dos eixos
    public void setEixos(int eixos) {
        this.eixos = eixos;
    }

    // getter dos eixos
    public int getEixos() {
        return eixos;
    }

    // método sobrescrito para exibição
    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Eixos: " + eixos);
        System.out.println("-----------------------------");
    }
}
