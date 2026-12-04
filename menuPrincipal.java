package frontend;

import backend.Engenheiro; 
import backend.ValidatorEngenheiro; 
import java.util.Scanner;
import java.util.ArrayList;  

public class menuPrincipal {
    public static void main(String[] args)
    {
        // Declaração de Variáveis: 
        int opcao=0; 
        serviceEngenheiro s = new serviceEngenheiro(); 
        ArrayList<Engenheiro> engenheiros = new ArrayList<>(); // estou a criar a lista de arrays, em que tudo aponta para NULL.
        Engenheiro engenheiro = null;
        ValidatorEngenheiro v = new ValidatorEngenheiro(); 
        Scanner scanner = new Scanner(System.in); 

        // MENU PRINCIPAL: 
        do
        {
            System.out.print("\n---------- MENU ----------\n\n"); 
            System.out.println("1 - Registar Habitante;");
            System.out.println("2 - Registar Colónia;"); 
            System.out.println("3 - Registar Missao;"); 
            System.out.println("4 - Sair;\n");

            System.out.print("Introduza uma opcao: "); 
            opcao = scanner.nextInt(); 

            scanner.nextLine(); 

            switch (opcao)
            {
                // Registar Habitante: 
                case 1:
                    {
                        s.service(engenheiros, engenheiro, v, scanner); 
                        break; 
                    }

                // Registar Colónia: 
                case 2:
                    {
                        break; 
                    }

                // Registar Missão: 
                case 3:
                    {
                        break; 
                    }
                
                // Sair do Programa: 
                case 4:
                    {
                        break; 
                    }
            }

        }while(opcao != 4); 

        scanner.close();

        // O programa encerra aqui: 
        System.exit(0); 
    }
}
