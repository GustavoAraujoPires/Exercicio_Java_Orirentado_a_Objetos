import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Bem Vindo ao sistema de nota !!");
        System.out.println();

        Aluno aluno = new Aluno();

        System.out.print("Digite seu nome: ");
        aluno.setNome(sc.nextLine());
        System.out.println();

        System.out.print("Digite sua idade: ");
        aluno.setIdade(sc.nextInt());
        System.out.println();


        System.out.print("Digite sua nota do primeiro Bimestre: ");
        aluno.setN1(sc.nextDouble());
        System.out.println();

        System.out.print("Digite sua nota do segundo Bimestre: ");
        aluno.setN2(sc.nextDouble());
        System.out.println();

        System.out.print("Digite sua nota do terceiro Bimestre: " );
        aluno.setN3(sc.nextDouble());
        System.out.println();

        System.out.print("Digite sua nota do quarto Bimestre: " );
        aluno.setN4(sc.nextDouble());
        System.out.println();


        System.out.println("Resultado das notas !!!!!");
        System.out.print("Nome: " + aluno.getNome());
        System.out.println();
        System.out.print("Idade: " + aluno.getIdade());
        System.out.println();
        System.out.print("Nota final: " + aluno.calcularNota());
        System.out.println();
        System.out.print("Conselho final: " + aluno.aprovado());



        sc.close();
        }
    }
