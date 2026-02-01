package Desafios.sistema_livraria;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Biblioteca {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean openSis = true;

        ArrayList<Livro> livros = new ArrayList<>();
        ArrayList<Emprestimo> emprestimos = new ArrayList<>();

        // AUTORES
        Autor autor1 = new Autor(1, "J. K. Rowling", LocalDate.of(1965, 7, 31));
        Autor autor2 = new Autor(2, "J. R. R. Tolkien", LocalDate.of(1892, 1, 3));
        Autor autor3 = new Autor(3, "George R. R. Martin", LocalDate.of(1948, 9, 20));
        Autor autor4 = new Autor(4, "Machado de Assis", LocalDate.of(1839, 6, 21));
        Autor autor5 = new Autor(5, "George Orwell", LocalDate.of(1903, 6, 25));

        // LIVROS
        livros.add(new Livro(1, "Harry Potter e a Pedra Filosofal", autor1));
        livros.add(new Livro(2, "Harry Potter e a Câmara Secreta", autor1));
        livros.add(new Livro(3, "O Senhor dos Anéis: A Sociedade do Anel", autor2));
        livros.add(new Livro(4, "O Hobbit", autor2));
        livros.add(new Livro(5, "A Guerra dos Tronos", autor3));
        livros.add(new Livro(6, "Dom Casmurro", autor4));
        livros.add(new Livro(7, "Memórias Póstumas de Brás Cubas", autor4));
        livros.add(new Livro(8, "1984", autor5));
        livros.add(new Livro(9, "A Revolução dos Bichos", autor5));

        System.out.println("Ola visitante!! Bem vindo a nossa biblioteca >_<");

        while (openSis) {

            System.out.println("\nComo podemos ajudar hoje?");
            System.out.println("1 - Deseja ver a lista de livros disponíveis? Digite 'Sim'");
            System.out.println("2 - Para sair digite 'Nao'");
            String opcao = scanner.next().toLowerCase();

            switch (opcao) {

                case "sim":
                    System.out.println();

                    ArrayList<Livro> livrosDisponiveis = listarLivrosDisponiveis(livros);

                    if (livrosDisponiveis.isEmpty()) {
                        System.out.println("Nao ha livros disponiveis no momento.");
                        break;
                    }

                    for (Livro livro : livrosDisponiveis) {
                        System.out.println("ID: " + livro.getId());
                        System.out.println("Titulo: " + livro.getTitulo());
                        System.out.println("Autor: " + livro.getAutor().getNome());
                        System.out.println("---------------------------");
                    }

                    System.out.println("\nDeseja emprestar algum dos livros? Digite 'Sim' ou 'Nao'");
                    String emprestarLivro = scanner.next().toLowerCase();

                    if (emprestarLivro.equals("sim")) {

                        scanner.nextLine(); 

                        System.out.println("Qual o seu nome?");
                        String nomeCliente = scanner.nextLine();

                        System.out.println("Qual o id do livro que deseja emprestar?");
                        int idLivro = scanner.nextInt();

                        boolean livroEncontrado = false;

                        for (Livro livro : livros) {
                            if (livro.getId() == idLivro) {
                                livroEncontrado = true;

                                if (!livro.isDisponivel()) {
                                    System.out.println("Desculpe, esse livro nao esta disponivel para emprestimo.");
                                } else {
                                    Emprestimo novoEmprestimo =
                                            new Emprestimo(5, livro, nomeCliente);
                                    emprestimos.add(novoEmprestimo);
                                    livro.setDisponivel(false);
                                    System.out.println("Livro emprestado com sucesso.");
                                }
                                break;
                            }
                        }

                        if (!livroEncontrado) {
                            System.out.println("Livro nao encontrado.");
                        }
                    }
                    break;

                case "nao":
                    System.out.println("Ate mais!");
                    openSis = false;
                    break;

                default:
                    System.out.println("Entrada invalida. Digite apenas 'Sim' ou 'Nao'.");
            }
        }

        scanner.close();
    }

    public static ArrayList<Livro> listarLivrosDisponiveis(ArrayList<Livro> livros) {
        ArrayList<Livro> disponiveis = new ArrayList<>();

        for (Livro livro : livros) {
            if (livro.isDisponivel()) {
                disponiveis.add(livro);
            }
        }

        return disponiveis;
    }
}
