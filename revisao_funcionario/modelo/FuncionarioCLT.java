package modelo;

import java.time.LocalDate;

public abstract class FuncionarioCLT extends Funcionario {
    protected double enCargos;
    

    public FuncionarioCLT(LocalDate dataAdimissao, int matricula, double salarioBase, String cpf,
            LocalDate dataNascimento, String nome, double enCargos) {
        super(dataAdimissao, matricula, salarioBase, cpf, dataNascimento, nome);
        this.enCargos = enCargos;
    }

    public double calcularEncargos() {
        return salarioBase * (enCargos/100);
    }

    public abstract double calcularSalario();
}
