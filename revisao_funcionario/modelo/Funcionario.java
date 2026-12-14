package modelo;

import java.time.LocalDate;

public abstract class Funcionario extends Pessoa {
    protected  int matricula;
    protected LocalDate dataAdimissao;
    protected double salarioBase;

    public Funcionario(LocalDate dataAdimissao, int matricula, double salarioBase, String cpf, LocalDate dataNascimento, String nome) {
        super(cpf, dataNascimento, nome);
        this.dataAdimissao = dataAdimissao;
        this.matricula = matricula;
        this.salarioBase = salarioBase;
    }


    public int getMatricula() {
        return matricula;
    }
    public LocalDate getDataAdimissao() {
        return dataAdimissao;
    }

    public void reajustarSalario(double percentual){
        this.salarioBase = salarioBase * percentual;
    }
    public abstract double calcularSalario();

}
