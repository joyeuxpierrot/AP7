package AP7.AP7_2.main;

import AP7.AP7_2.entidade.*;
import AP7.AP7_2.repositorio.*;

public class Main {
    public static void main(String[] args) {
        
        RepositorioClientes repositorioClientes = new RepositorioClientes();
        RepositorioContasLista repositorioContas = new RepositorioContasLista();
        
        System.out.println("=== 1. CADASTRO DE CLIENTES ===");
        
       
        Cliente cliente1 = new Cliente("João Paulo", "111.222.333-44", new Endereco("Rua das Flores", "Centro", 100));
        
        Cliente cliente2 = new Cliente("Maria Aparecida", "555.666.777-88", new Endereco("Av. Paulista", "Bela Vista", 2000));
        
        Cliente cliente3 = new Cliente("Carlos José", "999.888.777-66", new Endereco("Rua do Bosque", "Jardim", 50));

        //inserindo no repositório
        repositorioClientes.inserir(cliente1);
        repositorioClientes.inserir(cliente2);
        repositorioClientes.inserir(cliente3);
        
        repositorioClientes.listar();

        
        System.out.println("\n=== 2. CADASTRO DE CONTAS ===");
        
        Conta conta1 = new Conta("1001", 500.00, cliente1);
        Conta conta2 = new Conta("2002", 1500.50, cliente2);

        repositorioContas.inserir(conta1);
        repositorioContas.inserir(conta2);

        repositorioContas.listar();
        
        System.out.println("Total de contas criadas (Static): " + Conta.obterTotalContas());


        System.out.println("\n=== 3. OPERAÇÕES E REPOSITÓRIO ===");
        
        //buscando conta no repositório
        Conta contaEncontrada = repositorioContas.procurar("1001");
        
        if(contaEncontrada != null){
            System.out.println("--> Creditando na conta de: " + contaEncontrada.getCliente().getNome());
            contaEncontrada.creditar(200.00);
            repositorioContas.atualizar(contaEncontrada); //atualiza repositório
        }

        System.out.println("\n=== 4. TESTE DE TRANSFERÊNCIA (TAXA APÓS 5) ===");
        
        Conta c1 = repositorioContas.procurar("1001"); // Saldo atual aprox 700
        Conta c2 = repositorioContas.procurar("2002"); // Saldo atual aprox 1500

        if (c1 != null && c2 != null) {
            //loop para testar o contador de transferências
            for (int i = 1; i <= 5; i++) {
                //transferindo 10 reais repetidamente
                c1.transferir(c2, 10.00); 
            }
            
            System.out.println("\n[INFO] Transferências finalizadas. Saldos atualizados:");
            System.out.println("Conta 1001: " + c1.getSaldo());
            System.out.println("Conta 2002: " + c2.getSaldo());
            
            //persistindo alterações
            repositorioContas.atualizar(c1);
            repositorioContas.atualizar(c2);

            System.out.println("\n=== RELATÓRIO FINAL DE CONTAS ===");
            System.out.println("(Verifique se os saldos mudaram e se a taxa foi cobrada)");
            repositorioContas.listar();
        }
    }
}