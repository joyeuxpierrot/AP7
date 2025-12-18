package AP7.AP7_2.repositorio;

import java.util.ArrayList;

import AP7.AP7_2.entidade.*;

public class RepositorioContasLista {
    private ArrayList<Conta> listaContas;

    public RepositorioContasLista (){
        this.listaContas = new ArrayList<Conta>();
    }
    
    public void inserir(Conta c) {
        //checa se conta c não existe em listaContas (boolean)
        //se sim, ele adiciona
        if (!listaContas.contains(c)){
            this.listaContas.add(c);
        } else {
            System.out.println("Esta conta já existe!");
        }
    }

    public void remover(String numero) {
        Conta c = procurar(numero);
        if (c != null) {
            //se a condição for positiva, ele remove a conta da lista
            this.listaContas.remove(c);
            System.out.println("Conta removida com sucesso.");
        } else {
            System.out.println("Não foi possivel localizar a conta.");
        }
    }

    public void atualizar(Conta c) {
        Conta contaOriginal = procurar(c.getNumero());
        if (contaOriginal != null) {
            contaOriginal.creditar(c.getSaldo());
            System.out.println("Conta atualizada com sucesso.");
        } else {
            System.out.println("Não foi possivel localizar a conta.");
        }
    }

    public Conta procurar (String numero) {
        //percorre a lista para encontrar a conta e compara com o numero
        for (Conta c : listaContas) {
            if (c.getNumero().equals(numero)){
                //se achar, retorna a conta
                return c;
            }
        }
        return null;
    }

    public Conta procurar (Cliente cliente) {
        for (Conta c : listaContas) {
            if (c.getCliente().getCPF().equals(cliente.getCPF())){
                return c;
            }
        }
        return null;
    }
    public void listar() {
        //verifica se a lista tem conteúdo
        if (this.listaContas.isEmpty()) {
            System.out.println("Não há contas cadastradas.");
        } else {
            System.out.println("--- Listagem de Contas ---");
            for (Conta c : this.listaContas) {
                //aqui ele vai imprimir o objeto Conta.
                System.out.println(c); 
                System.out.println("--------------------------");
            }
        }
    }
    
}
