package Desafios.sistema_livraria;

import java.time.LocalDate;

public class Emprestimo {

    private Integer id;
    private Livro livro;
    private String nomeCliente; 
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;

    public Emprestimo(Integer id, Livro livro, String nomeCliente) {
        this.id = id;
        this.livro = livro;
        this.nomeCliente = nomeCliente;
        this.dataEmprestimo = LocalDate.now();
        this.dataDevolucao = null;
        livro.setDisponivel(false);
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Livro getLivro() {
        return livro;
    }

    public void setLivro(Livro livro) {
        this.livro = livro;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public void setDataEmprestimo(LocalDate dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(LocalDate dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

}

/*
 * Emprestimo
 * 
 * id: Identificador único do empréstimo
 * livro: Livro que foi emprestado (objeto do tipo Livro)
 * nomeCliente: Nome do cliente que pegou o livro emprestado
 * dataEmprestimo: Data que o empréstimo foi realizado
 * dataDevolucao: Data que o livro foi devolvido (pode ser nula se ainda não foi
 * devolvido)
 * 
 */