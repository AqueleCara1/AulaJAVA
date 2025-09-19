package data2808;
import java.util.Scanner;


public class aula3 {
    public static void main(String []args){

        byte idade = 127;
        System.out.println("Minha idade é : " + idade);

        double precoProduto = 199.99;
        System.out.println("O preço do produto é : " + precoProduto);


        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe o porcentual de deconto ( Ex : 0.15 ) :");
        // aplicar denconto de 15%s
        double desconto =  0 ; //scanner.nextDouble()
        double precoProdutoComDesconto = precoProduto * (1 - desconto);
        System.out.println("Após o desconto de " + desconto , " o preço do produto é : " + precoProdutoComDesconto);
        scanner.close();

        boolean aprovado = true;
        boolean booleaN = false;
        System.err.println("Aprovado : " + aprovado);
        System.out.println("O valor do boolean é " + booleaN);
    }

    
    
}
