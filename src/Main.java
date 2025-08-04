import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Scanner scan = new Scanner(System.in);

        System.out.println("Digite seu primeiro nome:");
        String nome = scan.nextLine();
        System.out.println("Agora digite um número positivo:");
        int num = scan.nextInt();

        //Crescente
        for (int n1 = 1;(num+1) > n1; n1++){
            System.out.println(n1);
        }

        //Decrescente
        for (int n1 = 1;(num+1) < n1; n1--) {
            System.out.println(n1);
        }

        if (nome.length() > 6){
            for (int n1 = 0; num > n1; n1++){
                System.out.println(nome);
            }
        }else {
            System.out.println(nome);
        }
        System.out.println("Fim do programa.");
    }
}




// Receber: nome, número positivo.
//fazer: mostrar o número decrescente, e decrescente.
//se o nome tiver mais doq 6 letras: exibir n vezes, se não: exibir 1 vez


