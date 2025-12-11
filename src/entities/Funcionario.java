package entities;

public abstract class Funcionario {

    //VARIVEIS
    private String nome;
    private Double rendaanual;

    //CONSTRUTORES


    public Funcionario(String nome, Double rendaanual) {
        this.nome = nome;
        this.rendaanual = rendaanual;
    }

    //GET E SET
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getRendaanual() {
        return rendaanual;
    }

    public void setRendaanual(Double rendaanul) {
        this.rendaanual = rendaanul;
    }

    public abstract Double taxa();

}
