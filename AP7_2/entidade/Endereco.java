package AP7.AP7_2.entidade;

public class Endereco {
    private String rua, bairro;
    private int numerodaCasa;

    public Endereco (){
        this(null, null, 0);
    }

    public Endereco (String rua, String bairro){
        this(rua, bairro, 0); // Ajustado para chamar o construtor principal corretamente
    }

    public Endereco (int numero){
        this(null, null, numero);
    }

    public Endereco(String rua, String bairro, int numero) {
        this.rua = rua;
        this.bairro = bairro;
        this.numerodaCasa = numero; 
    }

    public String getRua (){
        return this.rua;
    }

    public String getBairro (){
        return this.bairro;
    }
    public int getNumero(){
        return this.numerodaCasa;
    }
    
    // Adicionei um toString simples para facilitar a visualização no Main
    public String toString() {
        return rua + ", " + numerodaCasa + " - " + bairro;
    }
}