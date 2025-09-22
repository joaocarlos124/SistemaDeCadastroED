package br.com.seu_nome.projeto_ed.app;

import br.com.seu_nome.projeto_ed.entidade.Livro;
import br.com.seu_nome.projeto_ed.estruturas.FilaEncadeada;
import br.com.seu_nome.projeto_ed.estruturas.ListaEncadeadaSimples;
import br.com.seu_nome.projeto_ed.interfaces.IFila;
import br.com.seu_nome.projeto_ed.interfaces.ILista;

public class Main {

    public static void main(String[] args) {
        ILista listaDeLivros = new ListaEncadeadaSimples();
        IFila filaDeLivros = new FilaEncadeada();

        Livro livro1 = new Livro(1, "O Senhor dos Anéis", "Fantasia");
        Livro livro2 = new Livro(2, "Duna", "Ficção Científica");
        Livro livro3 = new Livro(3, "1984", "Distopia");
        Livro livro4 = new Livro(4, "O Guia do Mochileiro das Galáxias", "Ficção Científica");

        listaDeLivros.inserir(livro1);
        listaDeLivros.inserir(livro2);
        listaDeLivros.inserir(livro3);
        listaDeLivros.inserir(livro4);

        filaDeLivros.enfileirar(livro1);
        filaDeLivros.enfileirar(livro2);
        filaDeLivros.enfileirar(livro3);
        filaDeLivros.enfileirar(livro4);

        System.out.println("\n=== ESTADO INICIAL DAS ESTRUTURAS ===");
        listaDeLivros.listarTodos();
        filaDeLivros.listarTodos();

        System.out.println("\n=== BUSCAS E MEDIÇÃO DE DESEMPENHO ===");

        long inicioBuscaLista = System.nanoTime();
        Livro livroEncontradoLista = listaDeLivros.buscarPorId(3);
        long fimBuscaLista = System.nanoTime();
        long tempoGastoLista = fimBuscaLista - inicioBuscaLista;

        System.out.println("Busca por ID=3 na Lista:");
        System.out.println("Resultado: " + livroEncontradoLista);
        System.out.println("Tempo gasto: " + tempoGastoLista + " nanossegundos.");

        long inicioBuscaFila = System.nanoTime();
        Livro livroEncontradoFila = filaDeLivros.buscarPorNome("Duna");
        long fimBuscaFila = System.nanoTime();
        long tempoGastoFila = fimBuscaFila - inicioBuscaFila;

        System.out.println("\nBusca por nome='Duna' na Fila:");
        System.out.println("Resultado: " + livroEncontradoFila);
        System.out.println("Tempo gasto: " + tempoGastoFila + " nanossegundos.");

        System.out.println("\n=== ESTRUTURAS APÓS REMOÇÃO ===");
        System.out.println("Removendo da Fila (FIFO):");
        Livro livroRemovido = filaDeLivros.desenfileirar();
        System.out.println("Livro removido: " + livroRemovido);

        System.out.println("\nEstado final da Fila:");
        filaDeLivros.listarTodos();

        System.out.println("\nEstado final da Lista (sem remoção):");
        listaDeLivros.listarTodos();
    }
}