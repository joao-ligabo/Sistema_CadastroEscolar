import java.util.Scanner;

public class Project {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Quanto alunos voce quer cadastrar: ");
        int qtdAlunos = input.nextInt();
        input.nextLine();

        String[] nomes = new String[qtdAlunos];
        double[] nota1 = new double[qtdAlunos];
        double[] nota2 = new double[qtdAlunos];


        for (int i = 0; i < qtdAlunos; i++) {
            if (qtdAlunos > 1 && i > 0) {
                System.out.println("  ");
                System.out.println("-------------------------------------------------");
                System.out.println("Digite OUTRO aluno: ");
            } else {
                System.out.println("Digite o nome do aluno: ");
            }

            nomes[i] = input.nextLine();
            System.out.print("Digite a primeira nota: ");
            nota1[i] = input.nextDouble();
            input.nextLine();
            if (nota1[i] < 0 || nota1[i] > 10) {
                System.out.println("Primeira nota inválida! Programa encerrado.");
                break;
            }
            System.out.print("Digite a segunda nota: ");
            nota2[i] = input.nextDouble();
            input.nextLine();
            if (nota2[i] < 0 || nota2[i] > 10) {
                System.out.println("Segunda nota inválida! Programa encerrado.");
                break;
            }

        }

        String opcao = "";
        do {
            System.out.println(" ");
            System.out.println("===== Sistema Escolar de Notas =====");

            System.out.println(" 1 - Mostrar todas médias dos alunos");
            System.out.println(" 2 - Mostrar apenas aprovados");
            System.out.println(" 3 - Mostrar apenas reprovados");
            System.out.println(" 4 - Procurar aluno pelo nome cadastrado");
            System.out.println(" 5 - Adicionar um novo aluno");
            System.out.println(" 6 - Sair");

            System.out.println("Escolha uma das opções acima: ");
            opcao = input.nextLine();
            System.out.println("====================================");

            switch (opcao) {
                    case "1":
                        for (int i = 0; i < qtdAlunos; i++) {
                            double media = (nota1[i] + nota2[i]) / 2;
                            System.out.println("A media do " + nomes[i] + " é " + media);
                        }
                        break;

                case "2":
                    System.out.println("---Alunos Aprovados---");
                    boolean achouAprovado = false;

                    for (int i = 0; i < qtdAlunos; i++) {
                        double media = (nota1[i] + nota2[i]) / 2;
                        if (media >= 7) {
                            System.out.println(nomes[i] + ", média = " + media);
                            achouAprovado = true;
                        }
                    }

                    if (!achouAprovado) {
                        System.out.println("Nenhum aluno encontrado!");
                    }
                    break;

                case "3":
                    System.out.println("---Alunos Reprovados---");
                    boolean achouReprovado = false;

                    for (int i = 0; i < qtdAlunos; i++) {
                        double media = (nota1[i] + nota2[i]) / 2;
                        if (media < 7) {
                            System.out.println(nomes[i] + ", média = " + media);
                            achouReprovado = true;
                        }
                    }

                    if (!achouReprovado) {
                        System.out.println("Nenhum aluno encontrado!");
                    }
                    break;

                case "4":
                    System.out.println("---Aluno Pelo nome cadastrado---");
                    System.out.println("Qual aluno voce deseja procurar: ");
                    String nomeProcurar = input.nextLine();

                    boolean encontrado = false;

                    for (int i = 0; i < qtdAlunos; i++) {
                        if (nomes[i].equalsIgnoreCase(nomeProcurar)) {
                            double media = (nota1[i] + nota2[i]) / 2;
                            System.out.println(nomeProcurar + " /  média = " + media);
                            encontrado = true;
                            break;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("ERRO: O aluno '" + nomeProcurar + "' não está cadastrado no sistema.");
                    }
                    break;

                case "5":
                    String[] novosNomes = new String[qtdAlunos + 1];
                    double[] novasNotas1 = new double[qtdAlunos + 1];
                    double[] novasNotas2 = new double[qtdAlunos + 1];

                    for (int i = 0; i < qtdAlunos; i++) {
                        novosNomes[i] = nomes[i];
                        novasNotas1[i] = nota1[i];
                        novasNotas2[i] = nota2[i];
                    }

                    System.out.print("Nome do novo aluno: ");
                    novosNomes[qtdAlunos] = input.nextLine();
                    System.out.print("Primeira nota: ");
                    novasNotas1[qtdAlunos] = input.nextDouble();
                    System.out.print("Segunda nota: ");
                    novasNotas2[qtdAlunos] = input.nextDouble();
                    input.nextLine();

                    nomes = novosNomes;
                    nota1 = novasNotas1;
                    nota2 = novasNotas2;
                    qtdAlunos++;

                    System.out.println("Aluno adicionado com sucesso!");
                    break;

                case "6":
                    System.out.println("---Saindo do sistema---");
                    System.out.println("Obrigado por usar o Sistema Escolar. Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida! Por favor, escolha de 1 a 5.");
                    break;

            }
        } while (!opcao.equals("6"));


    }
}