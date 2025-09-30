package br.com.usbsystem.model;

public abstract class Funcionario {

    private String nome;
    private String cpf;
    private Endereco endereco;
    private double salarioFixo;

//Construtores do "Funcionarios".
    public Funcionario() {

    }

    public Funcionario(String nome, String cpf, Endereco endereco, double salarioFixo) {
        this.nome = nome;
        this.cpf = cpf;
        this.endereco = endereco;
        this.salarioFixo = salarioFixo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public double getSalarioFixo() {
        return salarioFixo;
    }

    public void setSalarioFixo(double salarioFixo) {
        this.salarioFixo = salarioFixo;
    }


//Está pegando os unicos atributos que irá mudar de acordo com o funcionário.
    public abstract double getBonus();

    public abstract String getDetalhamento();
}
