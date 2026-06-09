package applications;

import entities.Aluno;
import entities.Biblioteca;
import entities.Livro;
import entities.enums.Alunos;
import entities.enums.Emprestimos;
import entities.enums.Livros;
import entities.enums.Sistema;

import java.util.InputMismatchException;
import java.util.Scanner;

public final class Menu {
    Scanner sc = new Scanner(System.in);
    Biblioteca biblioteca= new Biblioteca();

    // Menu principal da biblioteca
    public void menuPrincipal() {
        char resp;

        do {
            System.out.println(
                    "==============================="+
                            "\nDigite a opção que gostaria de realizar"+
                            "\n[1]- Pegar livro emprestado"+
                            "\n[2]- Sair"+
                            "\n==============================="
            );
            resp = sc.next().charAt(0);

            if (resp == '1') {
                System.out.println("Informe o número de matricula do aluno:");
                try {
                    int matricula = sc.nextInt();

                    if (biblioteca.verificarMatricula(matricula)) {

                        Aluno aluno = biblioteca.getAlunoAtual();

                        if (!aluno.verificarMultas()) {

                            if (!aluno.verificarEmprestimos()) {
                                menuEmprestimo(aluno);
                            } else
                                System.out.println(Emprestimos.LIMITE_EMPRESTIMOS);

                        } else
                            System.out.println(Emprestimos.EMPRESTIMO_BLOQUEADO_MULTA);

                    } else
                        System.out.println(Alunos.ALUNO_NAO_ENCONTRADO);

                } catch (InputMismatchException e) {
                    System.out.println(Alunos.MATRICULA_INVALIDA);
                    sc.nextLine(); // Limpar buffer
                }
            }
            else if (resp == '2') {
                System.out.println(Sistema.FECHAR_SISTEMA);
            }
            else
                System.out.println(Sistema.OPCAO_INVALIDA);

        } while(resp!='2');

        sc.close();
    }

    // Menu de realização e confirmação de emprestimos
    private void menuEmprestimo(Aluno aluno) {
        System.out.println("Informe o código do livro:");
        try {
            int codLivro = sc.nextInt();

            if (biblioteca.verificarLivro(codLivro)) {
                Livro livro = biblioteca.getLivroAtual();

                if (livro.verificarDisponivel()) {
                    char confirmacao;

                    do {
                        System.out.println(
                                "===============================" +
                                        "\nVocê deseja pegar este livro emprestado?:" +
                                        "\n" + livro.resumoLivro() +
                                        "\n[1]- Sim" +
                                        "\n[2]- Não" +
                                        "\n==============================="
                        );
                        confirmacao = sc.next().charAt(0);

                        if (confirmacao == '1') {
                            System.out.println(Emprestimos.EMPRESTIMO_REALIZADO);
                            aluno.adicionarEmprestimo();
                            livro.tirarDisponibilidade();
                        } else if (confirmacao == '2') {
                            System.out.println(Emprestimos.EMPRESTIMO_CANCELADO);
                        } else
                            System.out.println(Sistema.OPCAO_INVALIDA);

                    } while (confirmacao != '1' && confirmacao != '2');
                } else
                    System.out.println(Livros.LIVRO_INDISPONIVEL);

            } else
                System.out.println(Livros.LIVRO_NAO_ENCONTRADO);
        } catch (InputMismatchException e) {
            System.out.println(Livros.LIVRO_INVALIDO);
            sc.nextLine(); // Limpar buffer
        }
    }
}
