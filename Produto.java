import java.util.Scanner;


public class Produto {
    Scanner sc = new Scanner(System.in);
    
    String nome;
    float preco;
    int estoque;


    public void NovoProduto(){
        System.out.print("Qual o nome do produto:");
        nome = sc.nextLine();

        System.out.println("preco do " + nome);
        preco = sc.nextFloat();

        System.out.print("O quanto tem no estoque:");
        estoque = sc.nextInt();
    }

}