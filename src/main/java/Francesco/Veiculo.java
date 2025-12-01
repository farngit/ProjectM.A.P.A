package Francesco;

// classe representando um veículo
public class Veiculo {

    // atributos do veículo
    private String placa;
    private int ano;

    // construtor padrão
    public Veiculo() {
    }

    // construtor com os parâmetros
    public Veiculo(String placa, int ano) {
        this.placa = placa;
        this.ano = ano;
    }

    // setter da placa
    public void setPlaca(String placa) {
        this.placa = placa;
    }

    // setter do ano
    public void setAno(int ano) {
        this.ano = ano;
    }

    // getter da placa
    public String getPlaca() {
        return placa;
    }

    // getter do ano
    public int getAno() {
        return ano;
    }

    // método para exibir os dados do veículo
    public void exibirDados() {
        System.out.println("Placa: " + placa);
        System.out.println("Ano: " + ano);
        System.out.println("-----------------------------");
    }
}

