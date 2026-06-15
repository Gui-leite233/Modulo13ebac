/*  TODO: Crie o objeto Aluno, com atributos e métodos de sua preferência.
 *  
 *  TODO: Crie um vetor "nota" de n posições, representando a quantidade de provas que os alunos fizeram no ano.
 *  
 *  TODO: Permita que um usuário crie n Alunos e digite os valores das notas que cada aluno tirou durante o ano.
 *  
 *  TODO: Ao final, exiba os dados de cada aluno e as médias de cada um. As médias representam a soma das notas dividido pela quantidade de notas.
 *  
 *  TODO: Crie cada aluno com parâmetros de construtores de sua escolha. O objeto aluno deve seguir os padrões de modificadores de acesso vistos no módulo para a construção de um POJO.
 *  
 *  TODO: Não permita que um aluno tenha uma nota menor do que zero ou maior do que 10. Informe o usuário que ele digitou uma nota inválida e precisa repreencher a nota em caso de invalidez.
 * */


import java.util.Scanner;

import com.entity.Aluno;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Quantos alunos pretende adicionar? ");
        int qtdAlunos = in.nextInt();

        Aluno[] alunos = new Aluno[qtdAlunos];


        for (int i = 0; i < qtdAlunos; i++) {
            
            System.out.println("\nDigite o nome do Aluno ["+ (i+1) +"]: ");
            String nome = in.next();

            System.out.println("Digite a quantidade de provas no qual esse aluno teve: ");
            int qtdProvas = in.nextInt();

            
            System.out.println("Digite a turma no qual o aluno se encontra: ");
            String turma = in.next();


            Aluno aluno = new Aluno(nome, qtdProvas, turma);


            for (int j = 0; j < qtdProvas; j++) {
                int nota = - 1;
                while (nota < 0 || nota > 10) {
                    System.out.println("Digite a nota da prova "+(j+1)+" (0 a 10): ");
                    nota = in.nextInt();
                    if (nota < 0 || nota > 10) {
                        System.out.println("Nota inválida! Digite um valor entre 0 e 10.");
                    }
                }
                aluno.addNota(nota);
            }
            alunos[i] = aluno;

        }

        System.out.println("\n===== RESULTADO FINAL =====");
        for (Aluno a : alunos) {
            a.exibirNotas();
            System.out.println("Média: " + a.mediaNotas());
            System.out.println("Matrícula: " + a.getMatricula());
            System.out.println("---------------------------");
        }

        in.close();
    }
}
