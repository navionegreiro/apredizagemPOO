package modelo;

import java.time.LocalDate;

public abstract class Estagiario extends Funcionario {

    protected double bolsaAuxilio;
    protected  int cargaHoraria;
    public Estagiario(LocalDate dataAdimissao, int matricula, double salarioBase, String cpf, LocalDate dataNascimento,
            String nome, double bolsaAuxilio, int cargaHoraria) {
        super(dataAdimissao, matricula, salarioBase, cpf, dataNascimento, nome);
        this.bolsaAuxilio = bolsaAuxilio;
        this.cargaHoraria = cargaHoraria;
    }
    public int getCargaHoraria() {
        return cargaHoraria;
    }
    
        public abstract double calcularSalario();
        
}
