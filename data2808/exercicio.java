package data2808;
import java.util.Scanner;

import data2808.Aluno;

public class exercicio {
 
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Aluno aluno1 = new Aluno();

        System.out.println("Digite o Nome do aluno :");
        aluno1.nome = scanner.nextLine();

        System.out.println("Digite o RA do aluno :");
        aluno1.ra = scanner.nextLine();

        System.out.println("Digite o nome da materia :");
        aluno1.materia = scanner.nextLine();

        while (aluno1.nota < 0 || aluno1.nota > 10) {
            System.out.print("Digite a nota da matéria :");
            double notaRecebida = scanner.nextDouble();
            aluno1.atribuiNota(notaRecebida);
        }

        System.out.println("O aluno foi " + aluno1.foiAprovado() + " na matéria: " + aluno1.materia);
        System.out.println(aluno1.informacoesDoAluno());
        scanner.close();
    }
}   

class Aluno {
    String nome = null;
    String ra = null;
    String materia = null;
    double nota = -1;

    Aluno() {}

    public String informacoesDoAluno(){
        return "Nome: " + this.nome + " | RA: " + this.ra + " | Matéria: " + this.materia + " | Nota: " + this.nota;
    }

    public String foiAprovado(){
        if (this.nota >= 7){
            return "Aprovado";
        } else {
            return "Reprovado";
        }
    }

    public void atribuiNota(double notaRecebida){
        if (notaRecebida < 0){
            System.out.println("A nota deve ser maior ou igual a 0 (Zero).");
            return;
        } else if (notaRecebida > 10){
            System.out.println("A nota deve ser menor ou igual a 10 (Dez).");
            return;
        }
        this.nota = notaRecebida;
    }
}
