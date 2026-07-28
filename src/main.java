import java.util.Scanner;

public class main {

    public static void main(String[] args) {s
        Scanner sc = new Scanner(System.in);
        System.out.printf("Digite o primeiro numero: ");
        int num1 = sc.nextInt();
        System.out.printf("Digite o segundo numero: ");
        int num2 = sc.nextInt();
        if(num1>num2){
            System.out.printf("o maior numero e " +num1);
        }
        else if(num2>num1){
            System.out.printf("o maior numero e " +num2);

        }
        else {
            System.out.printf("os numeros sao iguais");

        }

    }
}
