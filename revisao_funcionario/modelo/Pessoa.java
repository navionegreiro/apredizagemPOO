package modelo;

import java.time.LocalDate;

public abstract class Pessoa {
    private String nome;
    private  String cpf;
    private LocalDate dataNascimento;

    public Pessoa(String cpf, LocalDate dataNascimento, String nome) {
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.nome = nome;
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

    public String apresentar() {
        return "Pessoa [nome=" + nome + ", cpf=" + cpf + ", dataNascimento=" + dataNascimento + "]";
    }

    public boolean validarDados() {
        return nome != null
               && !nome.isBlank()
               && cpf != null
               && !cpf.isBlank()
               && dataNascimento != null;
    }
}
