package AP7.AP7_2.entidade;
import AP7.AP7_2.utilitario.Contador;

public class Conta {
    private String numero;
    private double saldo;

    Cliente cliente;
    
    private static int contadordeContas = 0; 
    
    Contador contador; // Mantido nome original

    Conta() {
        this("", 0.0, null);
    }
    
    public Conta(String numero, double saldo, Cliente cliente) {
        this.numero = numero;
        this.saldo = (saldo < 0) ? 0 : saldo;
        this.cliente = cliente;
        
        contadordeContas++; //incrementa o total de contas
        this.contador = new Contador(); 
    }
    
    Conta(String numero){
        this(numero, 0.0, null);
    }
    Conta(double saldo){
        this("", saldo, null);
    }

    public void creditar(double valor){
        if (valor > 0) {
            this.saldo += valor;
        }
    }
    
    public void debitar(double valor){
        if (this.saldo >= valor){ 
            this.saldo -= valor;
        }
        else {
            System.out.println("Saldo insuficiente para debitar!");
        }
    }

    public void transferir(Conta destino, double valor){
        if (this.saldo >= valor) {
            this.debitar(valor);
            destino.creditar(valor);
            
            //incrementa o contador de transferências dessa conta
            contador.incrementarContador(); 
        } else {
            System.out.println("Saldo insuficiente para transferência.");
        }
        
        //checa se atiingiu o limite
        if (contador.consultarContador() == 5 ){
            System.out.println("Limite de transferências atingido. Será cobrado $2.");
            this.debitar(2);
            contador.zerarContador();
        }
    }


    public static int obterTotalContas(){
        return contadordeContas;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    public String getNumero(){
        return this.numero;
    }

    public double getSaldo(){
        return this.saldo;
    }

    public Cliente getCliente(){
        return this.cliente;
    }

    public String getCPF(){
        if (this.cliente != null) {
            return this.cliente.getCPF();
        }
        return null;
    }

    public String toString() {
        return "Conta Nº: " + this.numero + 
               " Saldo: $ " + this.saldo + 
               " Titular: " + (this.cliente != null ? this.cliente.toString() : "Sem Titular"); 
    }
}