package frontend;

import backend.*;
import java.util.Scanner;

public class Login {
    private int opcao = 0;

    public void mostrarMenu(Scanner scanner) {
        do {
            System.out.println("\n------ MENU LOGIN ------\n");
            System.out.println("1 - Login Supervisor");
            System.out.println("2 - Login Habitante");
            System.out.println("3 - Voltar");
            System.out.print("Opcao: ");

            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer

            switch (opcao) {
                case 1:
                    //login supervisor
                    //fazer uma funcao que detete se é gestor ou admin para evitar de ter de fazer outro menu
                    break;
                case 2:
                    //login habitante
                    //igual a acima...
                    break;
                case 3:
                    System.out.println("A voltar ao menu principal...");
                    break;
                default:
                    System.out.println("Opcao invalida.");
                    break;
            }
        } while (opcao != 3);
    }


}