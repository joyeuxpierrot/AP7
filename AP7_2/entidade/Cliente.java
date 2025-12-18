package AP7.AP7_2.entidade;

public class Cliente {
    private String nome, cpf;
    private Endereco endereco;

    public Cliente (String nome, String cpf, Endereco endereco) {
        this.nome = nome;
        this.cpf = cpf;
        this.endereco = endereco;
    }

    public String getNome(){
        return this.nome;
    }
    public String getCPF(){
        return this.cpf;
    }

    public Endereco getEndereco(){
        return this.endereco;
    }

    public String toString() {
        return " Nome: " + this.nome + " | CPF: " + this.cpf + "| Endereço: " + endereco;
    }
}
