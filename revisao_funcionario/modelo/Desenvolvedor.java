package modelo;

import java.time.LocalDate;

public class Desenvolvedor extends FuncionarioCLT{
    private String liguagemPrincipal;
    private String nivel;
    
    public Desenvolvedor(LocalDate dataAdimissao, int matricula, double salarioBase, String cpf,
            LocalDate dataNascimento, String nome, double enCargos, String liguagemPrincipal, String nivel) {
        super(dataAdimissao, matricula, salarioBase, cpf, dataNascimento, nome, enCargos);
        this.liguagemPrincipal = liguagemPrincipal;
        this.nivel = nivel;
    }

    public String getLiguagemPrincipal() {
        return liguagemPrincipal;
    }

    public void desenvolver(){
        System.out.println("Desenvolvimento utilizando " + liguagemPrincipal);
    }

    public double calcularSalario(){
        
    }
    public String apresentar(){
        return 
    }
}
