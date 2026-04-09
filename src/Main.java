import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int senha = 1234;
        int tentativa = sc.nextInt();
        int tentativas = 0;

        while (tentativa != senha){
            if (tentativa != senha){
                System.out.println("Senha inválida, tente novamente! ");
                tentativa = sc.nextInt();
                tentativas++;
            }
            }
        System.out.println("Login Sucesso!");
        System.out.println("Você tentou: " + tentativas + " vezes");

    }

    }
