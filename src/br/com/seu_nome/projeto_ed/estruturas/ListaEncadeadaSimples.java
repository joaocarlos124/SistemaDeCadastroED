package br.com.seu_nome.projeto_ed.estruturas;

import br.com.seu_nome.projeto_ed.entidade.Livro;
import br.com.seu_nome.projeto_ed.interfaces.ILista;

public class ListaEncadeadaSimples implements ILista {
    private No inicio;

    public ListaEncadeadaSimples() {
        this.inicio = null;
    }

    @Override
    public void inserir(Livro livro) {
        No novoNo = new No(livro);
        if (inicio == null) {
            inicio = novoNo;
        } else {
            No atual = inicio;
            while (atual.proximo != null) {
                atual = atual.proximo;
            }
            atual.proximo = novoNo;
        }
    }

    @Override
    public Livro remover(int id) {
        if (inicio == null) {
            return null;
        }

        if (inicio.dado.getId() == id) {
            Livro livroRemovido = inicio.dado;
            inicio = inicio.proximo;
            return livroRemovido;
        }

        No atual = inicio;
        while (atual.proximo != null && atual.proximo.dado.getId() != id) {
            atual = atual.proximo;
        }

        if (atual.proximo != null) {
            Livro livroRemovido = atual.proximo.dado;
            atual.proximo = atual.proximo.proximo;
            return livroRemovido;
        }

        return null;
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
        System.out.println("--- Elementos na Lista ---");
        No atual = inicio;
        if (atual == null) {
            System.out.println("Lista vazia.");
            return;
        }
        while (atual != null) {
            System.out.println(atual.dado);
            atual = atual.proximo;
        }
        System.out.println("--------------------------");
    }
}