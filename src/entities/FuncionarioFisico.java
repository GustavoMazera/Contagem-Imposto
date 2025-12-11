package entities;

public class FuncionarioFisico extends Funcionario{

    private Double gastosaude;

    public FuncionarioFisico(String nome, Double rendaanual, Double gastosaude) {
        super(nome, rendaanual);
        this.gastosaude = gastosaude;
    }

    @Override
    public Double taxa() {
        if (getRendaanual() >= 20000.00){
            return  (getRendaanual() * 0.25)  - (gastosaude *0.5);
        }
        else {
            return  getRendaanual() * 0.20 - (gastosaude *0.5);
        }
    }
}
