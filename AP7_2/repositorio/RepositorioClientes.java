package AP7.AP7_2.repositorio;

import java.util.ArrayList;

import AP7.AP7_2.entidade.*;

public class RepositorioClientes {
    private ArrayList<Cliente> listaClientes;

    public RepositorioClientes() {
        this.listaClientes = new ArrayList<Cliente>();
    }

    public void inserir(Cliente c) {
        //verifica se já existe alguém com esse CPF usando
        Cliente existente = procurar(c.getCPF());

        if (existente == null) {
            //se não existir, adiciona e mostra o nome
            this.listaClientes.add(c);
            System.out.println("Cliente " + c.getNome() + " cadastrado com sucesso.");
        } else {
            //se já existe, avisa exatamente quem é
            System.out.println("Erro: O cliente " + c.getNome() + " (CPF: " + c.getCPF() + ") já está cadastrado!");
        }
    }

    public void remover(String cpf) {
        Cliente c = procurar(cpf);
        if (c != null) {
            System.out.println("--- Removendo: " + c.getNome() + " (CPF: " + c.getCPF() + ") ---");
            this.listaClientes.remove(c);
            
        } else {
            System.out.println("Não foi possível localizar o cliente com o CPF " + cpf + " para remoção.");
        }
    }

    public void atualizar(Cliente c) {
        Cliente clienteOriginal = procurar(c.getCPF());
        if (clienteOriginal != null) {
            // Aqui você deve usar os setters (ex: setNome, setEndereco) para passar os dados de 'c' para 'clienteOriginal'
            System.out.println("Cliente atualizado com sucesso.");
        } else {
            System.out.println("Não foi possível localizar o cliente.");
        }
    }

    public Cliente procurar(String cpf) {
        for (Cliente c : listaClientes) {
            if (c.getCPF().equals(cpf)) {
                return c;
            }
        }
        return null;
    }

    public void listar() {
        if (this.listaClientes.isEmpty()) {
            System.out.println("Não há clientes cadastrados.");
        } else {
            System.out.println("--- Listagem de Clientes ---");
            for (Cliente c : this.listaClientes) {
                // aqui ele vai imprimir o objeto Cliente usando o método toString()
                System.out.println(c);
                System.out.println("----------------------------");
            }
        }
    }
}