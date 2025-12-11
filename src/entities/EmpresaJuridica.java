package entities;

public class EmpresaJuridica extends  Funcionario{

    private int numerofuncionarios;

    public EmpresaJuridica(String nome, Double rendaanual, int numerofuncionarios) {
        super(nome, rendaanual);
        this.numerofuncionarios = numerofuncionarios;
    }

    @Override
    public Double taxa() {
        if (numerofuncionarios >= 10){
            return getRendaanual() * 0.14;
        }
        else {
            return getRendaanual() * 0.16;
        }
    }

}
