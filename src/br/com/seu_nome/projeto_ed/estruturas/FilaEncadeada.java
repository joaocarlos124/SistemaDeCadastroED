package br.com.seu_nome.projeto_ed.estruturas;

import br.com.seu_nome.projeto_ed.entidade.Livro;
import br.com.seu_nome.projeto_ed.interfaces.IFila;

public class FilaEncadeada implements IFila {
    private No inicio;
    private No fim;

    public FilaEncadeada() {
        this.inicio = null;
        this.fim = null;
    }

    @Override
    public void enfileirar(Livro livro) {
        No novoNo = new No(livro);
        if (fim == null) {
            inicio = novoNo;
            fim = novoNo;
        } else {
            fim.proximo = novoNo;
            fim = novoNo;
        }
    }

    @Override
    public Livro desenfileirar() {
        if (inicio == null) {
            return null;
        }
        Livro livroRemovido = inicio.dado;
        inicio = inicio.proximo;
        if (inicio == null) {
            fim = null;
        }
        return livroRemovido;
    }

    @Override
    public Livro buscarPorId(int id) {
        No atual = inicio;
        while (atual != null) {
            if (atual.dado.getId() == id) {
                return atual.dado;
            }
            atual = atual.proximo;
        }
        return null;
    }

    @Override
    public Livro buscarPorNome(String nome) {
        No atual = inicio;
        while (atual != null) {
            if (atual.dado.getNome().equalsIgnoreCase(nome)) {
                return atual.dado;
            }
            atual = atual.proximo;
        }
        return null;
    }

    @Override
    public void listarTodos() {
        System.out.println("--- Elementos na Fila ---");
        No atual = inicio;
        if (atual == null) {
            System.out.println("Fila vazia.");
            return;
        }
        while (atual != null) {
            System.out.println(atual.dado);
            atual = atual.proximo;
        }
        System.out.println("-------------------------");
    }
}