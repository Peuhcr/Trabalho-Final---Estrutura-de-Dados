package hospital.modelo;

import hospital.estrutura.ListaEncadeada;

public class Paciente {
    private final int prontuario;
    private String nome;
    private String cpf;
    private int idade;
    private String telefone;
    private Prioridade prioridade;
    private final ListaEncadeada<Consulta> historico;

    public Paciente(int prontuario, String nome, String cpf, int idade, String telefone) {
        this.prontuario = prontuario;
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
        this.telefone = telefone;
        this.historico = new ListaEncadeada<>();
    }

    public int getProntuario() {
        return prontuario;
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

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(Prioridade prioridade) {
        this.prioridade = prioridade;
    }

    public ListaEncadeada<Consulta> getHistorico() {
        return historico;
    }

    public int getTotalConsultas() {
        return historico.tamanho();
    }

    @Override
    public String toString() {
        String prioridadeTexto = prioridade == null ? "Não triado" : prioridade.getDescricao();
        return "Prontuário: " + prontuario
                + " | Nome: " + nome
                + " | CPF: " + cpf
                + " | Idade: " + idade
                + " | Telefone: " + telefone
                + " | Prioridade: " + prioridadeTexto
                + " | Consultas: " + getTotalConsultas();
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (!(objeto instanceof Paciente)) {
            return false;
        }
        Paciente outro = (Paciente) objeto;
        return prontuario == outro.prontuario;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(prontuario);
    }
}
