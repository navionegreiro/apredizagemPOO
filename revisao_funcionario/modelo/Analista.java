package modelo;

import java.time.LocalDate;

public class Analista extends FuncionarioCLT {
    
    
    public Analista(LocalDate dataAdimissao, int matricula, double salarioBase, String cpf, LocalDate dataNascimento,
            String nome, double enCargos, String areaAtuacao, String certificacao) {
        super(dataAdimissao, matricula, salarioBase, cpf, dataNascimento, nome, enCargos);
        this.areaAtuacao = areaAtuacao;
        this.certificacao = certificacao;
    }
    private String areaAtuacao ;
    private String certificacao;
    
    public void analisarDemandas(){

    }
    public double calcularSalario(){

    }
    public String aprensentar(){
        return
    }
}
