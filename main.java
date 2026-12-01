import java.util.Scanner;
public class Main{
    public static void main(String [] args){
        Scanner sc =  new Scanner ( System.in);

        System.out.println("DIgite o nome do produto: ");
        String produtos = sc.nextLine();
        System.out.println("Digite o preço: ");
        double preco = sc.nextDouble();
        System.out.println("Digite a quantidade: ");
        int quantidade = sc.nextInt();
        System.out.println(" Digite o desconto: ");
        double desconto = sc.nextDouble();

        double subtotal = quantidade * preco;

        if (desconto > subtotal){
            System.out.println("Desconto invaliodo; ");
        }else {

            double total = subtotal - desconto;

            System.out.println("Produto :" + produtos);
            System.out.println("Subtotal : R$" + subtotal);
            System.out.println("o valor final : R$" + total);


        }
    }
}
