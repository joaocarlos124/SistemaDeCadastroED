package br.com.seu_nome.projeto_ed.interfaces;

import br.com.seu_nome.projeto_ed.entidade.Livro;

public interface IFila {
    void enfileirar(Livro livro);
    Livro desenfileirar();
    Livro buscarPorId(int id);
    Livro buscarPorNome(String nome);
    void listarTodos();
}